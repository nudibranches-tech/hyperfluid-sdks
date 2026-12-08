// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RestartVirtualMachineResponse {
    /// The token written to `spec.restartRequest`. The restart is handled
    /// once the operator stamps it on the virtual machine it runs.
    pub restart_request: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RestartVirtualMachineResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(restart_request: impl Into<String>) -> Self {
        Self {
            restart_request: restart_request.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RestartVirtualMachineResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("restart_request")?;
        let rest = fields.rest()?;
        Ok(Self {
            restart_request: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RestartVirtualMachineResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("restart_request", &self.restart_request)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RestartVirtualMachineResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RestartVirtualMachineResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
