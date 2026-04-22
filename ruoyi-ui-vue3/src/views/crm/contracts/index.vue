<template>
  <CrmCrudPage :config="crmConfigs.contracts" />
</template>

<script setup>
import CrmCrudPage from '../components/CrmCrudPage.vue'
import { crmConfigs } from '../configs'
</script>
