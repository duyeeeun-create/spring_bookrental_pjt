<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<script>
	function createAccountForm() {
		console.log('createAccountForm()');	
		
		let form = document.create_account_form;
		
		if(form.a_m_id.value === ''){
			alert("INPUR ADMIN ID");
			form.a_m_id.focus();
			
		}else if(form.a_m_pw.value === ''){
			alert("INPUR ADMIN PW");
			form.a_m_pw.focus();
			
		}else if (form.a_m_pw_again.value === ''){
			alert("INPUR ADMIN PW AGAIN");
			form.a_m_pw_again.focus();
			
		}else if (form.a_m_pw.value !== form.a_m_pw_again.value){
			alert("Please cheack your PW again");
			form.a_m_pw.value = '';
			form.a_m_pw_again.value = '';
			form.a_m_pw.focus();
			
		}else if (form.a_m_name.value === ''){
			alert("INPUR ADMIN NAME");
			form.a_m_name.focus();
			
		}else if (form.a_m_gender.value === ''){
			alert("INPUR ADMIN GENDER");
			form.a_m_gender.focus();
			
		}else if (form.a_m_part.value === ''){
			alert("INPUR ADMIN PART");
			form.a_m_part.focus();
			
		}else if (form.a_m_position.value === ''){
			alert("INPUR ADMIN POSITION");
			form.a_m_position.focus();
			
		}else if (form.a_m_mail.value === ''){
			alert("INPUR ADMIN MAIL");
			form.a_m_mail.focus();
			
		}else if (form.a_m_phone.value === ''){
			alert("INPUR ADMIN PHONE");
			form.a_m_phone.focus();
			
		}else{
			form.submit();
		}												
	}

</script>