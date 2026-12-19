// this file is @generated
use super::asked_permission::AskedPermission;

#[derive(Clone, Debug, PartialEq)]
pub struct FileCodeAccessAskRequest {
    /// The permissions asked for together, 1 to 10.
    pub permissions: Vec<AskedPermission>,

    /// Why the agent needs them, shown to the owner. 1 to 2000 characters.
    pub reason: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FileCodeAccessAskRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(permissions: Vec<AskedPermission>, reason: impl Into<String>) -> Self {
        Self {
            permissions,
            reason: reason.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FileCodeAccessAskRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("permissions")?;
        let field_1 = fields.required("reason")?;
        let rest = fields.rest()?;
        Ok(Self {
            permissions: field_0,
            reason: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FileCodeAccessAskRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("permissions", &self.permissions)?;
        out.put("reason", &self.reason)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FileCodeAccessAskRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FileCodeAccessAskRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
