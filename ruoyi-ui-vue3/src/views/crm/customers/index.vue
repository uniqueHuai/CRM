<template>
  <CrmCrudPage :config="crmConfigs.customers" />
</template>

<script setup>
import CrmCrudPage from '../components/CrmCrudPage.vue'
import { crmConfigs } from '../configs'
</script>
