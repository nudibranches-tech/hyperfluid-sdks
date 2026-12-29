// this file is @generated
use super::item_status::ItemStatus;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct WorkloadItemStatus {
    pub destination: String,

    pub held_by_environment: bool,

    pub key: String,

    /// List name, or "(environment)" for what the environment applies.
    pub list: String,

    pub status: ItemStatus,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WorkloadItemStatus {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        destination: impl Into<String>,
        held_by_environment: bool,
        key: impl Into<String>,
        list: impl Into<String>,
        status: impl Into<ItemStatus>,
    ) -> Self {
        Self {
            destination: destination.into(),
            held_by_environment,
            key: key.into(),
            list: list.into(),
            status: status.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for WorkloadItemStatus {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("destination")?;
        let field_1 = fields.required("heldByEnvironment")?;
        let field_2 = fields.required("key")?;
        let field_3 = fields.required("list")?;
        let field_4 = fields.required("status")?;
        let rest = fields.rest()?;
        Ok(Self {
            destination: field_0,
            held_by_environment: field_1,
            key: field_2,
            list: field_3,
            status: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for WorkloadItemStatus {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("destination", &self.destination)?;
        out.put("heldByEnvironment", &self.held_by_environment)?;
        out.put("key", &self.key)?;
        out.put("list", &self.list)?;
        out.put("status", &self.status)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for WorkloadItemStatus {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for WorkloadItemStatus {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
