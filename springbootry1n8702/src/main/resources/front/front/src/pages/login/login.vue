<template>
<div>
	<div class="container" :style='{"minHeight":"100vh","alignItems":"center","background":"url(http://codegen.caihongy.cn/20231128/118d2cf91c67446c80dd2c687eaf99ef.png)","display":"flex","width":"100%","backgroundSize":"cover","backgroundPosition":"center center","backgroundRepeat":"no-repeat","justifyContent":"flex-end"}'>
		<el-form ref="loginForm" :model="loginForm" :style='{"padding":"40px 10% 20px 120px","boxShadow":"none","margin":"0","alignItems":"flex-end","flexDirection":"column","display":"flex","clipPath":"polygon(10% 0%, 100% 0, 100% 100%, 0% 100%)","justifyContent":"center","borderRadius":"10px","background":"rgba(255,255,255,.92)","width":"50%","backgroundSize":"cover","backgroundPosition":"right bottom","backgroundRepeat":"no-repeat","height":"100vh"}' :rules="rules">
			<div v-if="false" :style='{"margin":"30px 0","color":"#3B2E7E","textAlign":"center","width":"80%","lineHeight":"44px","fontSize":"24px","textShadow":"none","fontWeight":"bold","order":"2"}'>USER / LOGIN</div>
			<div v-if="true" :style='{"margin":"30px 0","color":"#3B2E7E","textAlign":"center","width":"100%","lineHeight":"44px","fontSize":"24px","fontWeight":"bold"}'>基于深度学习的图书推荐系统登录</div>
			<el-form-item v-if="loginType==1" class="list-item" :style='{"width":"100%","margin":"0 auto 40px","order":"3"}' prop="username">
				<div v-if="true" :style='{"width":"80px","lineHeight":"44px","fontSize":"16px","whiteSpace":"nowrap","color":"#3B2E7E","textAlign":"right"}'>账号：</div>
				<input :style='{"border":"1px solid #3B2E7E","padding":"0 20px","boxShadow":"none","outline":"none","color":"#000","outlineOffset":"none","borderRadius":"30px","background":"none","width":"500px","fontSize":"16px","height":"60px"}' v-model="loginForm.username" placeholder="请输入账号">
			</el-form-item>
			<el-form-item v-if="loginType==1" class="list-item" :style='{"width":"100%","margin":"0 auto 40px","order":"3"}' prop="password">
				<div v-if="true" :style='{"width":"80px","lineHeight":"44px","fontSize":"16px","whiteSpace":"nowrap","color":"#3B2E7E","textAlign":"right"}'>密码：</div>
				<input :style='{"border":"1px solid #3B2E7E","padding":"0 20px","boxShadow":"none","outline":"none","color":"#000","outlineOffset":"none","borderRadius":"30px","background":"none","width":"500px","fontSize":"16px","height":"60px"}' v-model="loginForm.password" placeholder="请输入密码" type="password">
			</el-form-item>

			<el-form-item v-if="roles.length>1" class="list-type" :style='{"width":"100%","padding":"0 0 0 80px","margin":"0px auto","order":"3"}' prop="role">
				<el-radio v-model="loginForm.tableName" :label="item.tableName" v-for="(item, index) in roles" :key="index" @change.native="getCurrentRow(item)">{{item.roleName}}</el-radio>
			</el-form-item>

			
			<el-form-item class="list-btn" :style='{"width":"100%","padding":"0 0 0 0px","margin":"20px auto","order":"5"}'>
				<el-button v-if="loginType==1" :style='{"border":"0","cursor":"pointer","padding":"0 24px","margin":"0px","outline":"none","color":"#fff","borderRadius":"30px","background":"#3B2E7E","width":"500px","fontSize":"26px","height":"60px"}' @click="submitForm('loginForm')">登录</el-button>
				<el-button v-if="loginType==1" :style='{"border":"0","cursor":"pointer","padding":"0 24px","margin":"0 5px","outline":"none","color":"#fff","borderRadius":"4px","background":"rgba(64, 158, 255, 1)","display":"none","width":"auto","fontSize":"14px","height":"44px"}' @click="resetForm('loginForm')">重置</el-button>
			</el-form-item>
			<div :style='{"padding":"0","margin":"20px 0 0","background":"none","display":"flex","width":"100%","justifyContent":"center","order":"50"}'>
			<router-link :style='{"cursor":"pointer","border":"1px solid #3B2E7E","padding":"0 20px","margin":"0 20px 10px","color":"#3B2E7E","alignItems":"center","display":"flex","textDecoration":"none","justifyContent":"center","borderRadius":"30px","background":"none","width":"auto","fontSize":"14px","lineHeight":"40px","height":"40px"}' :to="{path: '/register', query: {role: item.tableName,pageFlag:'register'}}" v-if="item.hasFrontRegister=='是'" v-for="(item, index) in roles" :key="index">注册{{item.roleName.replace('注册','')}}</router-link>
			</div>
			<div class="idea1" :style='{"width":"100%","background":"red","display":"none","height":"40px"}'></div>
			<div class="idea2" :style='{"width":"100%","background":"blue","display":"none","height":"40px"}'></div>
		</el-form>
    </div>
</div>
</template>

<script>
import menu from '@/config/menu'
export default {
	//数据集合
	data() {
		return {
            baseUrl: this.$config.baseUrl,
            loginType: 1,
			roleMenus: [],
			loginForm: {
				username: '',
				password: '',
				tableName: '',
				code: '',
			},
			role: '',
            roles: [],
			rules: {
				username: [
					{ required: true, message: '请输入账号', trigger: 'blur' }
				],
				password: [
					{ required: true, message: '请输入密码', trigger: 'blur' }
				]
			},
			codes: [{
				num: 1,
				color: '#000',
				rotate: '10deg',
				size: '16px'
			}, {
				num: 2,
				color: '#000',
				rotate: '10deg',
				size: '16px'
			}, {
				num: 3,
				color: '#000',
				rotate: '10deg',
				size: '16px'
			}, {
				num: 4,
				color: '#000',
				rotate: '10deg',
				size: '16px'
			}],
			flag: false,
			verifyCheck2: false,
		}
	},
  components: {
  },
	created() {
		this.roleMenus = menu.list()
		for(let item in this.roleMenus) {
		    if(this.roleMenus[item].hasFrontLogin=='是') {
		        this.roles.push(this.roleMenus[item]);
		    }
		}
		
	},
	mounted() {
	},
    //方法集合
    methods: {
		randomString() {
			var len = 4;
			var chars = [
			  'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k',
			  'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v',
			  'w', 'x', 'y', 'z', 'A', 'B', 'C', 'D', 'E', 'F', 'G',
			  'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R',
			  'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '0', '1', '2',
			  '3', '4', '5', '6', '7', '8', '9'
			]
			var colors = ['0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f']
			var sizes = ['14', '15', '16', '17', '18']
			
			var output = []
			for (var i = 0; i < len; i++) {
			  // 随机验证码
			  var key = Math.floor(Math.random() * chars.length)
			  this.codes[i].num = chars[key]
			  // 随机验证码颜色
			  var code = '#'
			  for (var j = 0; j < 6; j++) {
			    var key = Math.floor(Math.random() * colors.length)
			    code += colors[key]
			  }
			  this.codes[i].color = code
			  // 随机验证码方向
			  var rotate = Math.floor(Math.random() * 45)
			  var plus = Math.floor(Math.random() * 2)
			  if (plus == 1) rotate = '-' + rotate
			  this.codes[i].rotate = 'rotate(' + rotate + 'deg)'
			  // 随机验证码字体大小
			  var size = Math.floor(Math.random() * sizes.length)
			  this.codes[i].size = sizes[size] + 'px'
			}
		},
      getCurrentRow(row) {
        this.role = row.roleName;
      },
      submitForm(formName) {
        if (this.roles.length!=1) {
            if (!this.role) {
                this.$message.error("请选择登录用户类型");
                return false;
            }
        } else {
            this.role = this.roles[0].roleName;
            this.loginForm.tableName = this.roles[0].tableName;
        }
		if (!this.loginForm.username) {
			this.$message.error("请输入用户名");
			return;
		}
		if (!this.loginForm.password) {
			this.$message.error("请输入密码");
			return;
		}

		this.loginPost(formName)
      },
      resetForm(formName) {
        this.$refs[formName].resetFields();
      },
	  loginPost(formName) {
		this.$refs[formName].validate((valid) => {
		  if (valid) {
		    this.$http.get(`${this.loginForm.tableName}/login`, {params: this.loginForm}).then(res => {
		      if (res.data.code === 0) {
		        localStorage.setItem('frontToken', res.data.token);
		        localStorage.setItem('UserTableName', this.loginForm.tableName);
		        localStorage.setItem('username', this.loginForm.username);
		        // localStorage.setItem('adminName', this.loginForm.username);
		        localStorage.setItem('frontSessionTable', this.loginForm.tableName);
		        localStorage.setItem('frontRole', this.role);
		        localStorage.setItem('keyPath', 0);
		        this.$router.push('/');
		        this.$message({
		          message: '登录成功',
		          type: 'success',
		          duration: 1500,
		        });
		      } else {
		        this.$message.error(res.data.msg);
		      }
		    });
		  } else {
		    return false;
		  }
		});
	  },
    }
  }
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.container {
		position: relative;
		background: url(http://codegen.caihongy.cn/20231128/118d2cf91c67446c80dd2c687eaf99ef.png);
		
		.el-form-item {
		  & /deep/ .el-form-item__content {
		    width: 100%;
		  }
		}
		
		.list-item /deep/ .el-form-item__content {
			display: flex;
			width: 100%;
			align-items: center;
		}

		.list-code /deep/ .el-form-item__content {
			display: flex;
			align-items: center;
		}

		.list-type /deep/ .el-form-item__content {
			display: flex;
			justify-content: flex-start;
		}

		.list-btn /deep/ .el-form-item__content {
			display: flex;
			justify-content: center;
		}
		
		.list-item /deep/ .el-input .el-input__inner {
			border: 1px solid #3B2E7E;
			border-radius: 30px;
			padding: 0 20px;
			box-shadow: none;
			outline: none;
			color: #000;
			background: none;
			width: 500px;
			font-size: 16px;
			outline-offset: none;
			height: 60px;
		}
		
		.list-code /deep/ .el-input .el-input__inner {
			border: 1px solid #3B2E7E;
			border-radius: 30px;
			padding: 0 20px;
			outline: none;
			margin: 0 10px 0 0;
			color: #000;
			background: none;
			display: inline-block;
			vertical-align: middle;
			width: 390px;
			font-size: 16px;
			height: 60px;
		}

		.list-type /deep/ .el-radio__input .el-radio__inner {
			background: rgba(53, 53, 53, 0);
			border-color: #666666;
		}
		.list-type /deep/ .el-radio__input.is-checked .el-radio__inner {
			background: #3B2E7E;
			border-color: #3B2E7E;
		}
		.list-type /deep/ .el-radio__label {
			color: #666666;
			font-size: 14px;
		}
		.list-type /deep/ .el-radio__input.is-checked+.el-radio__label {
			color: #3B2E7E;
			font-size: 14px;
		}
	}

</style>
