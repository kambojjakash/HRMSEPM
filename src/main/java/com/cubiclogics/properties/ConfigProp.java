package com.cubiclogics.properties;

//public enum ConfigProp {
//
//	URL("https://m365online.sharepoint.com/sites/0428-EPM-2026/SitePages/EPM.aspx"),
//
//	BROWSER("chrome"), TIMEOUT("timeout"),
//
//	AdminEmailId("Shan@m365online.onmicrosoft.com"), AdminName("Shan R"), AdminTitle("SDET"), PASSWORD("1994@ind@gkk"),
//	HEADLESSMODE("no"),
//
//	//// Add User's and Manager's details from the azure - Details are Mandatory for
//	//// validation
//
//	UserName("Liz Wood"), UserEmailId("liz@m365online.onmicrosoft.com"), UserPassword("Cubic@365"),
//	UserTitle("Maketing _ Executive Senior"), UserDepartment("Digital - Marketing's"), UserEmployeeId("112233"),
//	UserDOJ("04/08/2020"), // Date should be in MM/DD/YYYY
//	UserCompany("Google INC"), UserGender("Female"), UserRole("User"),
//
//	ManagerName("Chris Lynn"), ManagerEmailId("chris.lynn@m365online.onmicrosoft.com"),
//	ManagerEmailPassword("Cubic@365"),
//
//	HRHeadAdminName("James Johnson"), HRHeadAdminEmailId("james@m365online.onmicrosoft.com"),
//	HRHeadAdminEmailPassword("Cubic@365"),
//
//	ManagerofManagerEmail("eden@m365online.onmicrosoft.com"), ManagerofManagerName("Eden Jayson"),
//	ManagerofManagerPassword("Cubic@365"),
//
//	ExternalManagerEmail("ekta.s@m365online.onmicrosoft.com"), ExternalManagerName("Ekta Singh"),
//	ExternalMangerPassword("Cubic@365"),
//
//	//// Additional Manager should be a manager of at least one user in the
//	//// application
//	AdditionalManagerEmail("maya.jane@m365online.onmicrosoft.com"), AdditionalManagerName("Maya Jane"),
//	AdditionalManagerPassword("Cubic@365"),
//
///////////// Dont Edit the Following Details /////////////////////////////////////
//
//	DepartmeentPageId("DeleteDepartment"), LocationPageId("DeleteDepartment"), JobTitlePageId("DeleteDepartment"),
//	CategoryPageId("EPMCategory-div9"),
//
//	KRAPageId("EpmQuestionbank"), GoalPageId("EPMGoleQuestionBank-divpage1"),
//	CompetencyPageId("EPMObjectiveQuestonBank-divpage1"), FeedbackTemplatePageId("tempalateList-div7"),
//	GlobalTemplatePageId("EPMRoleTemplates-pivotitem4"), MyTemplatePageId("EPMRoleTemplates-pivotitem6"),
//	AssignmentTemplatePageId("EPMAssignTemplate-div39"), OneonOneTemplatePageId("EPMOneOnOneAllTemplate-div8"),
//	// Page Ids
//	UserPageId("EpmUsers"), RatingPageId("Ratings-div9"), KPICyclePageId("EPMKpiAppraisal-div5"),
//	ThreeSixtyRatingPageId("feeedback-div8"), KPICycleAddUserPageId("EpmEmployeeSelection"),
//	KPICycleUserSelectionPageId("employeeSelectionPanel"), ThreeSixtyFeedbackRequestId("Epm360feedback-pivotitem4"),
//	ThreeSixtyReceivedId("Epm360feedback-pivotitem1"), ThreeSixtyGivenId("Epm360feedback-pivotitem2"),
//	ThreeSixtyActionId("Epm360feedback-pivotitem3"), ThreeSixtyMyTeamId("Epm360feedback-pivotitem5"),
//	PraiseGivenId("EPMGivenPraisesDiv25"), PraiseReceivedId(""), OneonOneMeetingId("EPMTaskList-div33"),
//	OneMeetingTaskId("EPMMyTask-div18"), MyTeamDirectReporteeId("EPMManagerViewDiv301"),
//	MyTeamInDirectReporteeId("EPMManagerViewDiv291"), AddAppraisalCycleDetailPageId("EPMAppraisal-div25"),
//	AppraisalCycleUserDetailPageId("EpmEmployeeSelection"), AppraisalCycleAddUserPageId("EPMEmployeeSelection-div24"),
//	ExtendAppraisalCyclePageId("HRExecutiveView-Pivotitem2"), InProgressPIPPageId("InProgressDiv15"),
//	CompletedPIPPageId("CompletedDiv14"), PIPPIPPageId("EmployeePIPDiv12"), KPICycleKRA("EPMKPI-div201"),
//	KPICycleGoal("EPMKPI-div207"), KPICycleCompetency("EPMKPI-div207"), KPICycleMYTeam("MYTeam-div192"),
//	KPICycleMTeamKRA("MYTeam-div159"), HRHeadAdminViewDetailPageId("EpmHRExecutiveViewForPaginationDetailList1"),
//	AddAdditionalReviewerPageId("EPMManagerViewDiv315"), MyDocumentsPageId("DocumentDetails-divpage1"),
//	MyTeamDocumentsPageId("EPMTeamDocument-divpage1"),
//	UserDocumentsPageId("DocumentDetails-divpage1"),
//	AllTeamDocumentsPageId("EPMAllteamDocuments-divpage2"),
//	AdditionalReviewPageId("EPMManagerAdditionalReviewDiv155"),
//	
//	
//	
//	
//	
//	UploadLogoURL("src/main/java/com/cubiclogics/testdata/HR365-Without-siteName-1.png"),
//	SampleExcelFile("src/main/java/com/cubiclogics/testdata/Sample.pdf"),
//	BulkKRAExcelFile("src/main/java/com/cubiclogics/testdata/AddBulkKRA.xlsx"),
//	BulkGoalsExcelFile("src/main/java/com/cubiclogics/testdata/AddBulkGoals.xlsx"),
//	BulkSkillsExcelFile("src/main/java/com/cubiclogics/testdata/AddBulkCompetency&Skills.xlsx"),
//	InputDataJsonFile("src/main/java/com/cubiclogics/testdata/Inputdata.json"),
//	InstuctionPDFFile("src/main/java/com/cubiclogics/testdata/Performance_Review_Samples.pdf"),
//	BulkUserFile("src/main/java/com/cubiclogics/testdata/BulkUsers.xlsx"),
//	
//	
//	KRAGoalSkillWithWeightage("src/main/java/com/cubiclogics/testdata/BulkTemplates/KRA_Goal_SKill_WithWeightage.xlsx"),
//	GoalSkillWithWeightage("src/main/java/com/cubiclogics/testdata/BulkTemplates/Goal_Skill_WithWeigtage.xlsx"),
//	KRASkillWithWeightage("src/main/java/com/cubiclogics/testdata/BulkTemplates/KRA_Skill_WithWeightage.xlsx"),
//	KRAGoalWithWeightage("src/main/java/com/cubiclogics/testdata/BulkTemplates/KRA_Goal_WithWeightage.xlsx"),
//	KRAWithWeightage("src/main/java/com/cubiclogics/testdata/BulkTemplates/KRA_WithWeightage.xlsx"),
//	GoalWithWeightage("src/main/java/com/cubiclogics/testdata/BulkTemplates/Goal_WithWeightage.xlsx"),
//	SkillWithWeightage("src/main/java/com/cubiclogics/testdata/BulkTemplates/Skill_WithWeightage.xlsx"),
//	
//	
//	
//	KRAGoalSkill("src/main/java/com/cubiclogics/testdata/BulkTemplates/KRA_Goal_Skill.xlsx"),
//	GoalSkill("src/main/java/com/cubiclogics/testdata/BulkTemplates/Goal_Skill.xlsx"),
//	KRASkill("src/main/java/com/cubiclogics/testdata/BulkTemplates/KRA_Skill.xlsx"),
//	KRAGoal("src/main/java/com/cubiclogics/testdata/BulkTemplates/KRA_Goal.xlsx"),
//	KRA("src/main/java/com/cubiclogics/testdata/BulkTemplates/KRA.xlsx"),
//	Goal("src/main/java/com/cubiclogics/testdata/BulkTemplates/Goal.xlsx"),
//	Skill("src/main/java/com/cubiclogics/testdata/BulkTemplates/Skill.xlsx"),
//	
//
//	;
//
//	private final String key;
//
//	ConfigProp(String key) {
//		this.key = key;
//	}
//
//	public String getKey() {
//		return key;
//	}
//
//}






public enum ConfigProp {

//	URL("https://megazap.sharepoint.com/sites/sitehrms/SitePages/HRMS.aspx"),
	URL("https://megazap.sharepoint.com/sites/ATHRMSSITE/SitePages/HRMS.aspx"),
	
	
	BROWSER("chrome"),
	TIMEOUT("timeout"),
	AdminEmailId("isaiahl@megazap.onmicrosoft.com"),
	AdminName("Isaiah Langer"),
	PASSWORD("Cubic@6444"),
	HEADLESSMODE("no"),
	DepartmeentPageId("DeleteDepartment"),
	LocationPageId("DeleteDepartment"),
	JobTitlePageId("DeleteDepartment"),
	CategoryPageId("EPMCategory-div9"),
	KRAPageId("EpmQuestionbank"),
	GoalPageId("EPMGoleQuestionBank-divpage1"),
	CompetencyPageId(""),
	FeedbackTemplatePageId("tempalateList-div7"),
	GlobalTemplatePageId("EPMRoleTemplates-pivotitem4"),
	MyTemplatePageId("EPMRoleTemplates-pivotitem6"),
	AssignmentTemplatePageId("EPMAssignTemplate-div39"),
	OneonOneTemplatePageId("EPMOneOnOneAllTemplate-div8"),
	//Page Ids
	UserPageId("EpmUsers"),
	RatingPageId("Ratings-div9"),
	KPICyclePageId("EPMKpiAppraisal-div5"),
	ThreeSixtyRatingPageId("feeedback-div8"),
	KPICycleAddUserPageId("EpmEmployeeSelection"),
	KPICycleUserSelectionPageId("employeeSelectionPanel"),
	ThreeSixtyFeedbackRequestId("Epm360feedback-pivotitem4"),
	ThreeSixtyReceivedId("Epm360feedback-pivotitem1"),
	ThreeSixtyGivenId("Epm360feedback-pivotitem2"),
	ThreeSixtyActionId("Epm360feedback-pivotitem3"),
	ThreeSixtyMyTeamId("Epm360feedback-pivotitem5"),
	PraiseGivenId("EPMGivenPraisesDiv25"),
	PraiseReceivedId(""),
	OneMeetingId("EPMTaskList-div33"),
	OneMeetingTaskId("EPMMyTask-div18"),
	MyTeamDirectReporteeId("EPMManagerViewDiv301"),
	MyTeamInDirectReporteeId("EPMManagerViewDiv291"),
	AddAppraisalCycleDetailPageId("EPMAppraisal-div25"),
	AppraisalCycleUserDetailPageId("EpmEmployeeSelection"),
	AppraisalCycleAddUserPageId("EPMEmployeeSelection-div24"),
	ExtendAppraisalCyclePageId("HRExecutiveView-Pivotitem2"),
	 InProgressPIPPageId("InProgressDiv15"),
		CompletedPIPPageId("CompletedDiv14"), PIPPIPPageId("EmployeePIPDiv12"), KPICycleKRA("EPMKPI-div201"),
		KPICycleGoal("EPMKPI-div207"), KPICycleCompetency("EPMKPI-div207"), KPICycleMYTeam("MYTeam-div192"),
		KPICycleMTeamKRA("MYTeam-div159"), HRHeadAdminViewDetailPageId("EpmHRExecutiveViewForPaginationDetailList1"),
		
		OneonOneMeetingId("EPMTaskList-div33"),
	
//	UploadLogoURL("src/main/java/com/cubiclogics/pm/testdata/HR365-Without-siteName-1.png"),
////	SampleExcelFile("src/main/java/com/cubiclogics/testdata/Sample.pdf"),
//	SampleExcelFile("src/main/java/com/cubiclogics/pm/testdata/Sample.pdf"),
//	BulkKRAExcelFile("src/main/java/com/cubiclogics/pm/testdata/AddBulkKRA.xlsx"),
//	BulkGoalsExcelFile("src/main/java/com/cubiclogics/pm/testdata/AddBulkGoals.xlsx"),
//	BulkSkillsExcelFile("src/main/java/com/cubiclogics/pm/testdata/AddBulkCompetency&Skills.xlsx"),
//	InputDataJsonFile("src/main/java/com/cubiclogics/pm/testdata/Inputdata.json"),
//	InstuctionPDFFile("src/main/java/com/cubiclogics/pm/testdata/Performance_Review_Samples.pdf"),
//	BulkUserFile("src/main/java/com/cubiclogics/testdata/BulkUsers.xlsx"),
	
	
	
	UploadLogoURL("src/main/java/com/cubiclogics/testdata/HR365-Without-siteName-1.png"),
	SampleExcelFile("src/main/java/com/cubiclogics/testdata/Sample.pdf"),
	BulkKRAExcelFile("src/main/java/com/cubiclogics/testdata/AddBulkKRA.xlsx"),
	BulkGoalsExcelFile("src/main/java/com/cubiclogics/testdata/AddBulkGoals.xlsx"),
	BulkSkillsExcelFile("src/main/java/com/cubiclogics/testdata/AddBulkCompetency&Skills.xlsx"),
	InputDataJsonFile("src/main/java/com/cubiclogics/testdata/Inputdata.json"),
	InstuctionPDFFile("src/main/java/com/cubiclogics/testdata/Performance_Review_Samples.pdf"),
	BulkUserFile("src/main/java/com/cubiclogics/testdata/BulkUsers.xlsx"),
	////Add User's and Manager's details from the azure - Details are Mandatory for validation

	UserName("Joni Sherman"),
	UserEmailId("jonis@megazap.us"),
	UserPassword("Y)463190944877ab"),
	UserTitle("HR"),
	UserDepartment("Admin"),
	UserEmployeeId("110190"),
	UserDOJ("01/09/2026"),// Date should be in MM/DD/YYYY
	UserCompany("Google INC"),
	UserGender("Female"),
	UserRole("Manager"),
//	HRHeadAdminName("James Johnson"),
	HRHeadAdminName("Adele Vance"),
	
//	ManagerName("Chris Lynn"),
//	ManagerEmailId("chris.lynn@m365online.onmicrosoft.com"),
//	ManagerEmailPassword("Cubic@365"),
	ManagerName("Joni Sherman"),
	ManagerEmailId("jonis@megazap.us"),
	ManagerEmailPassword("Y)463190944877ab"),
//	HRHeadAdminEmailId("james@m365online.onmicrosoft.com"),
	HRHeadAdminEmailId("adelev@megazap.onmicrosoft.com"),
//	HRHeadAdminEmailPassword("Cubic@365"),
	HRHeadAdminEmailPassword("Cu61C2025B"),
    ManagerofManagerEmail("eden@m365online.onmicrosoft.com"),
	ManagerofManagerName("Eden Jayson"),
	ManagerofManagerPassword("Cubic@365"),

	
	ExternalManagerEmail("ekta.s@m365online.onmicrosoft.com"),
	ExternalManagerName("Ekta Singh"),
	ExternalMangerPassword("Cubic@365")
	;
	
	
	

	private final String key;

	ConfigProp(String key) {
		this.key = key;
	}

	public String getKey() {
		return key;
	}

	
	
}


