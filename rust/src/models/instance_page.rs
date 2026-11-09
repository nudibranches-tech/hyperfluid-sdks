// this file is @generated
use super::object_instance::ObjectInstance;

/// A page of instances plus the cursor echoed back and whether more rows exist.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct InstancePage {
    /// `true` when the backing table has at least one more row past this page
    /// (computed by over-fetching one row, so it needs no `COUNT(*)`).
    pub has_more: bool,

    pub instances: Vec<ObjectInstance>,

    pub limit: i64,

    pub object_type_id: uuid::Uuid,

    pub offset: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InstancePage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        has_more: bool,
        instances: Vec<ObjectInstance>,
        limit: i64,
        object_type_id: uuid::Uuid,
        offset: i64,
    ) -> Self {
        Self {
            has_more,
            instances,
            limit,
            object_type_id,
            offset,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for InstancePage {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("has_more")?;
        let field_1 = fields.required("instances")?;
        let field_2 = fields.required("limit")?;
        let field_3 = fields.required("object_type_id")?;
        let field_4 = fields.required("offset")?;
        let rest = fields.rest()?;
        Ok(Self {
            has_more: field_0,
            instances: field_1,
            limit: field_2,
            object_type_id: field_3,
            offset: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InstancePage {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("has_more", &self.has_more)?;
        out.put("instances", &self.instances)?;
        out.put("limit", &self.limit)?;
        out.put("object_type_id", &self.object_type_id)?;
        out.put("offset", &self.offset)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InstancePage {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InstancePage {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
