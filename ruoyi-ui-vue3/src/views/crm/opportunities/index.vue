<template>
  <CrmCrudPage :config="crmConfigs.opportunities" />
</template>

<script setup>
import CrmCrudPage from '../components/CrmCrudPage.vue'
import { crmConfigs } from '../configs'
</script>
