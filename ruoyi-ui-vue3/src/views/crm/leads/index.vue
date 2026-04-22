<template>
  <CrmCrudPage :config="crmConfigs.leads" />
</template>

<script setup>
import CrmCrudPage from '../components/CrmCrudPage.vue'
import { crmConfigs } from '../configs'
</script>
