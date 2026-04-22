<template>
  <CrmCrudPage :config="crmConfigs.receivables" />
  <ReceiptsPanel />
</template>

<script setup>
import CrmCrudPage from '../components/CrmCrudPage.vue'
import { crmConfigs } from '../configs'
import ReceiptsPanel from './ReceiptsPanel.vue'
</script>
