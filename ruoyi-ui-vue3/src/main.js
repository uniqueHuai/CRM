import { createApp } from 'vue'
import ElementPlus from 'element-plus'
import * as ElementPlusIconsVue from '@element-plus/icons-vue'
import 'element-plus/dist/index.css'
import 'nprogress/nprogress.css'
import App from './App.vue'
import router from './router'
import { installPermissionDirective } from './directives/permission'
import './permission'
import './styles/index.scss'

const app = createApp(App)

app.use(ElementPlus)
Object.entries(ElementPlusIconsVue).forEach(([key, component]) => {
  app.component(key, component)
})
app.use(router)
installPermissionDirective(app)
app.mount('#app')
