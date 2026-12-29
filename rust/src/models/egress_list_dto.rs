// this file is @generated
use super::{egress_attacher_dto::EgressAttacherDto, egress_item_dto::EgressItemDto};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EgressListDto {
    pub attached_by: Vec<EgressAttacherDto>,

    pub created_at: Option<String>,

    pub description: Option<String>,

    pub display_name: Option<String>,

    pub inherit: bool,

    pub items: Vec<EgressItemDto>,

    pub name: String,

    /// The version the list was read at (opaque; moves only when its items
    /// or texts change). Give it back as `resource_version` on a whole-list
    /// update to refuse overwriting a newer list.
    pub resource_version: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EgressListDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        attached_by: Vec<EgressAttacherDto>,
        inherit: bool,
        items: Vec<EgressItemDto>,
        name: impl Into<String>,
        resource_version: impl Into<String>,
    ) -> Self {
        Self {
            attached_by,
            created_at: None,
            description: None,
            display_name: None,
            inherit,
            items,
            name: name.into(),
            resource_version: resource_version.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EgressListDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("attached_by")?;
        let field_1 = fields.optional("created_at")?;
        let field_2 = fields.optional("description")?;
        let field_3 = fields.optional("display_name")?;
        let field_4 = fields.required("inherit")?;
        let field_5 = fields.required("items")?;
        let field_6 = fields.required("name")?;
        let field_7 = fields.required("resource_version")?;
        let rest = fields.rest()?;
        Ok(Self {
            attached_by: field_0,
            created_at: field_1,
            description: field_2,
            display_name: field_3,
            inherit: field_4,
            items: field_5,
            name: field_6,
            resource_version: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EgressListDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("attached_by", &self.attached_by)?;
        crate::models::codec::put_some(out, "created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "display_name", &self.display_name)?;
        out.put("inherit", &self.inherit)?;
        out.put("items", &self.items)?;
        out.put("name", &self.name)?;
        out.put("resource_version", &self.resource_version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EgressListDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EgressListDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
