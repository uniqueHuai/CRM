<template>
  <CrmCrudPage :config="crmConfigs.templates" />
</template>

<script setup>
import CrmCrudPage from '../components/CrmCrudPage.vue'
import { crmConfigs } from '../configs'
</script>
