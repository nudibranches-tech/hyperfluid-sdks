// this file is @generated
use super::persistence_access::PersistenceAccess;

/// One persistent volume attached to the container, as returned to the UI.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PersistenceResponse {
    pub access: PersistenceAccess,

    pub mount_path: String,

    pub name: String,

    pub size: String,

    pub storage_class: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PersistenceResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        access: impl Into<PersistenceAccess>,
        mount_path: impl Into<String>,
        name: impl Into<String>,
        size: impl Into<String>,
    ) -> Self {
        Self {
            access: access.into(),
            mount_path: mount_path.into(),
            name: name.into(),
            size: size.into(),
            storage_class: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PersistenceResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("access")?;
        let field_1 = fields.required("mount_path")?;
        let field_2 = fields.required("name")?;
        let field_3 = fields.required("size")?;
        let field_4 = fields.optional("storage_class")?;
        let rest = fields.rest()?;
        Ok(Self {
            access: field_0,
            mount_path: field_1,
            name: field_2,
            size: field_3,
            storage_class: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PersistenceResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("access", &self.access)?;
        out.put("mount_path", &self.mount_path)?;
        out.put("name", &self.name)?;
        out.put("size", &self.size)?;
        crate::models::codec::put_some(out, "storage_class", &self.storage_class)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PersistenceResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PersistenceResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
