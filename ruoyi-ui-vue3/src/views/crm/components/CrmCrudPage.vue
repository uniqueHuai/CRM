<template>
  <section class="page">
    <BusinessList :title="config.title" :subtitle="config.subtitle">
      <template #toolbar>
        <el-button v-if="!config.readonly" v-hasPermi="[permission('add')]" type="primary" @click="openCreate">新增</el-button>
        <el-button @click="load">刷新</el-button>
      </template>

      <SearchForm v-model="query" :fields="config.search" @search="handleSearch" @reset="handleReset" />

      <el-table v-loading="loading" :data="rows" class="crm-table" border>
        <el-table-column type="index" width="56" label="#" />
        <el-table-column v-for="column in config.columns" :key="column.prop" v-bind="column">
          <template #default="{ row }">
            <StatusTag v-if="column.dictType" :dict-type="column.dictType" :value="row[column.prop]" />
            <span v-else>{{ formatCell(row[column.prop]) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="操作" fixed="right" width="320">
          <template #default="{ row }">
            <el-button link type="primary" @click="openDetail(row)">详情</el-button>
            <el-button v-if="hasAction('edit')" v-hasPermi="[permission('edit')]" link type="primary" @click="openEdit(row)">编辑</el-button>
            <el-button v-if="hasAction('assign')" v-hasPermi="[permission('assign')]" link @click="openAssign(row)">分配</el-button>
            <el-button v-if="hasAction('convert')" v-hasPermi="[permission('convert')]" link type="success" @click="openConvert(row)">转客户</el-button>
            <el-button v-if="hasAction('invalid')" link type="danger" @click="runAction(row, 'invalid')">无效</el-button>
            <el-button v-if="hasAction('release')" link type="warning" @click="runAction(row, 'release')">释放公海</el-button>
            <el-button v-if="hasAction('claim')" link type="success" @click="claim(row)">领取</el-button>
            <el-dropdown v-if="moreActions.length">
              <el-button link type="primary">更多</el-button>
              <template #dropdown>
                <el-dropdown-menu>
                  <el-dropdown-item v-for="action in moreActions" :key="action" @click="handleMore(row, action)">
                    {{ actionLabel(action) }}
                  </el-dropdown-item>
                </el-dropdown-menu>
              </template>
            </el-dropdown>
          </template>
        </el-table-column>
      </el-table>

      <div class="table-footer">
        <el-pagination
          v-model:current-page="query.pageNum"
          v-model:page-size="query.pageSize"
          layout="total, sizes, prev, pager, next"
          :total="total"
          @current-change="load"
          @size-change="load"
        />
      </div>
    </BusinessList>

    <DetailDrawer v-model="detailVisible" :title="`${config.title}详情`">
      <el-descriptions :column="1" border>
        <el-descriptions-item v-for="column in config.columns" :key="column.prop" :label="column.label">
          <StatusTag v-if="column.dictType" :dict-type="column.dictType" :value="current[column.prop]" />
          <span v-else>{{ formatCell(current[column.prop]) }}</span>
        </el-descriptions-item>
      </el-descriptions>
      <CustomerRelated v-if="config.resource === 'customers' && current.id" :customer-id="current.id" />
      <TemplateVersions v-if="showVersions" :template-id="current.id" />
      <ContractReceipts v-if="config.resource === 'contracts' && current.id" :contract-id="current.id" />
    </DetailDrawer>

    <EditDialog v-model="editVisible" :title="editTitle" :loading="saving" @confirm="submitEdit">
      <FieldForm ref="fieldFormRef" :fields="activeFields" :model="form" />
    </EditDialog>

    <EditDialog v-model="simpleVisible" :title="simpleTitle" :loading="saving" @confirm="submitSimple">
      <FieldForm ref="simpleFormRef" :fields="simpleFields" :model="simpleForm" />
    </EditDialog>
  </section>
</template>

<script setup>
import { computed, onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import BusinessList from '@/components/business/BusinessList.vue'
import SearchForm from '@/components/business/SearchForm.vue'
import DetailDrawer from '@/components/business/DetailDrawer.vue'
import EditDialog from '@/components/business/EditDialog.vue'
import StatusTag from '@/components/business/StatusTag.vue'
import { actionCrm, addCrm, getCrm, getCrmPath, listCrm, postCrm, updateCrm } from '@/api/crm'
import FieldForm from './FieldForm.vue'
import CustomerRelated from './CustomerRelated.vue'
import TemplateVersions from './TemplateVersions.vue'
import ContractReceipts from './ContractReceipts.vue'
import { dictOptions } from '../configs'

const props = defineProps({
  config: { type: Object, required: true }
})

const loading = ref(false)
const saving = ref(false)
const rows = ref([])
const total = ref(0)
const current = ref({})
const detailVisible = ref(false)
const editVisible = ref(false)
const simpleVisible = ref(false)
const simpleTitle = ref('')
const simpleFields = ref([])
const pendingSubmit = ref(null)
const fieldFormRef = ref()
const simpleFormRef = ref()
const showVersions = ref(false)
const form = reactive({})
const simpleForm = reactive({})
const query = reactive({ pageNum: 1, pageSize: 10 })

const editTitle = computed(() => (form.id ? `编辑${props.config.title}` : `新增${props.config.title}`))
const activeFields = computed(() => props.config.fields || [])
const moreActions = computed(() => (props.config.actions || []).filter((item) => !['detail', 'edit', 'assign', 'convert', 'invalid', 'release', 'claim'].includes(item)))

function hasAction(action) {
  return (props.config.actions || []).includes(action)
}

function permission(action) {
  return `${props.config.permissionBase || 'crm'}:${action}`
}

async function load() {
  loading.value = true
  try {
    const res = await listCrm(props.config.resource, query)
    rows.value = res.rows || res.data || []
    total.value = res.total || rows.value.length
  } finally {
    loading.value = false
  }
}

function handleSearch() {
  query.pageNum = 1
  load()
}

function handleReset() {
  Object.keys(query).forEach((key) => {
    if (!['pageNum', 'pageSize'].includes(key)) delete query[key]
  })
  query.pageNum = 1
  load()
}

async function openDetail(row) {
  showVersions.value = false
  current.value = await getCrm(props.config.resource, row.id).then((res) => res.data || res)
  detailVisible.value = true
}

function openCreate() {
  resetObject(form)
  editVisible.value = true
}

async function openEdit(row) {
  resetObject(form)
  Object.assign(form, await getCrm(props.config.resource, row.id).then((res) => res.data || res))
  editVisible.value = true
}

async function submitEdit() {
  await fieldFormRef.value.validate()
  saving.value = true
  try {
    if (form.id) {
      await updateCrm(props.config.resource, form.id, form)
    } else {
      await addCrm(props.config.resource, form)
    }
    ElMessage.success('保存成功')
    editVisible.value = false
    load()
  } finally {
    saving.value = false
  }
}

function openAssign(row) {
  openSimple('分配负责人', [
    { label: '负责人ID', prop: 'ownerUserId', required: true },
    { label: '部门ID', prop: 'deptId' }
  ], async () => actionCrm(props.config.resource, row.id, 'assign', simpleForm))
}

function openConvert(row) {
  openSimple('线索转客户', [
    { label: '客户名称', prop: 'customerName', required: true },
    { label: '联系人', prop: 'contactName' },
    { label: '手机号', prop: 'mobile' },
    { label: '备注', prop: 'remark', type: 'textarea' }
  ], async () => actionCrm(props.config.resource, row.id, 'convert', simpleForm))
}

function openStage(row) {
  openSimple('推进商机阶段', [
    { label: '目标阶段', prop: 'stage', type: 'select', options: dictOptions.opportunityStage, required: true },
    { label: '备注', prop: 'remark', type: 'textarea' }
  ], async () => actionCrm('opportunities', row.id, 'stage', simpleForm))
}

function openLost(row) {
  openSimple('输单原因', [
    { label: '输单原因', prop: 'lostReason', type: 'textarea', required: true }
  ], async () => actionCrm('opportunities', row.id, 'lost', simpleForm))
}

function openReceipt(row) {
  openSimple('登记回款', [
    { label: '回款编号', prop: 'receiptNo' },
    { label: '回款金额', prop: 'receiptAmount', type: 'number', required: true },
    { label: '回款日期', prop: 'receiptDate', type: 'date' },
    { label: '支付方式', prop: 'paymentMethod' },
    { label: '备注', prop: 'remark', type: 'textarea' }
  ], async () => postCrm('receipts', { ...simpleForm, receivableId: row.id }))
}

function openFromTemplate(row) {
  openSimple('从模板生成合同', [
    { label: '模板ID', prop: 'templateId', required: true },
    { label: '客户ID', prop: 'customerId', required: true },
    { label: '商机ID', prop: 'opportunityId' },
    { label: '合同名称', prop: 'contractName', required: true },
    { label: '合同金额', prop: 'contractAmount', type: 'number' }
  ], async () => postCrm('contracts/from-template', simpleForm))
  simpleForm.templateId = row.templateId || row.id
}

function openFile(row) {
  openSimple('登记合同附件', [
    { label: '文件ID', prop: 'fileId' },
    { label: '文件类型', prop: 'fileType' },
    { label: '文件名', prop: 'fileName', required: true }
  ], async () => postCrm(`contracts/${row.id}/files`, simpleForm))
}

function openSimple(title, fields, submitter) {
  resetObject(simpleForm)
  simpleTitle.value = title
  simpleFields.value = fields
  pendingSubmit.value = submitter
  simpleVisible.value = true
}

async function submitSimple() {
  await simpleFormRef.value.validate()
  saving.value = true
  try {
    await pendingSubmit.value()
    ElMessage.success('操作成功')
    simpleVisible.value = false
    load()
  } finally {
    saving.value = false
  }
}

async function runAction(row, action) {
  await ElMessageBox.confirm(`确认执行${actionLabel(action)}？`, '操作确认', { type: 'warning' })
  await actionCrm(props.config.resource, row.id, action)
  ElMessage.success('操作成功')
  load()
}

async function claim(row) {
  await postCrm(`customer-pool/${row.id}/claim`)
  ElMessage.success('领取成功')
  load()
}

async function handleMore(row, action) {
  if (action === 'stage') return openStage(row)
  if (action === 'won') return runAction(row, 'won')
  if (action === 'lost') return openLost(row)
  if (action === 'follow') return openFollow(row)
  if (action === 'publish') return runAction(row, 'publish')
  if (action === 'enable') return runAction(row, 'enable')
  if (action === 'disable') return runAction(row, 'disable')
  if (action === 'versions') return openVersions(row)
  if (action === 'fromTemplate') return openFromTemplate(row)
  if (action === 'submit') return runAction(row, 'submit-approval')
  if (action === 'approve') return runAction(row, 'approve')
  if (action === 'reject') return runAction(row, 'reject')
  if (action === 'sign') return runAction(row, 'sign')
  if (action === 'file') return openFile(row)
  if (action === 'receipt') return openReceipt(row)
}

function openFollow(row) {
  openSimple('新增跟进记录', [
    { label: '跟进方式', prop: 'followType' },
    { label: '跟进内容', prop: 'content', type: 'textarea', required: true },
    { label: '客户需求', prop: 'customerDemand', type: 'textarea' },
    { label: '客户异议', prop: 'customerObjection', type: 'textarea' },
    { label: '下一步动作', prop: 'nextAction' },
    { label: '下次跟进', prop: 'nextFollowTime', type: 'datetime' }
  ], async () => postCrm('follow-records', { ...simpleForm, customerId: row.id, targetType: 'CUSTOMER', targetId: row.id }))
}

async function openVersions(row) {
  current.value = row
  showVersions.value = true
  detailVisible.value = true
}

function actionLabel(action) {
  const labels = {
    stage: '阶段推进',
    won: '赢单',
    lost: '输单',
    follow: '跟进',
    publish: '发布',
    enable: '启用',
    disable: '停用',
    versions: '版本',
    fromTemplate: '模板生成',
    submit: '提交审批',
    approve: '审批通过',
    reject: '审批驳回',
    sign: '签约',
    file: '附件',
    receipt: '回款',
    invalid: '标记无效',
    release: '释放公海'
  }
  return labels[action] || action
}

function resetObject(target) {
  Object.keys(target).forEach((key) => delete target[key])
}

function formatCell(value) {
  return value === null || value === undefined || value === '' ? '-' : value
}

onMounted(load)
</script>
