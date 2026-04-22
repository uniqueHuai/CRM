<template>
  <CrmCrudPage :config="crmConfigs.pool" />
</template>

<script setup>
import CrmCrudPage from '../components/CrmCrudPage.vue'
import { crmConfigs } from '../configs'
</script>
