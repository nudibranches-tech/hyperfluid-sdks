// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DevWorkstationStatusResponse {
    pub message: Option<String>,

    pub phase: String,

    pub pod_name: Option<String>,

    pub pod_namespace: Option<String>,

    /// `WorkstationTemplate` name the workstation was created from. `None` =
    /// platform default base.
    pub template_ref: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DevWorkstationStatusResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(phase: impl Into<String>) -> Self {
        Self {
            message: None,
            phase: phase.into(),
            pod_name: None,
            pod_namespace: None,
            template_ref: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DevWorkstationStatusResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("message")?;
        let field_1 = fields.required("phase")?;
        let field_2 = fields.optional("pod_name")?;
        let field_3 = fields.optional("pod_namespace")?;
        let field_4 = fields.optional("template_ref")?;
        let rest = fields.rest()?;
        Ok(Self {
            message: field_0,
            phase: field_1,
            pod_name: field_2,
            pod_namespace: field_3,
            template_ref: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DevWorkstationStatusResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "message", &self.message)?;
        out.put("phase", &self.phase)?;
        crate::models::codec::put_some(out, "pod_name", &self.pod_name)?;
        crate::models::codec::put_some(out, "pod_namespace", &self.pod_namespace)?;
        crate::models::codec::put_some(out, "template_ref", &self.template_ref)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DevWorkstationStatusResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DevWorkstationStatusResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
