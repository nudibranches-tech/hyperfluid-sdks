// this file is @generated
use super::egress_item_dto::EgressItemDto;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EgressReviewItemDto {
    pub author_hint: Option<String>,

    pub harbor_id: String,

    pub harbor_slug: String,

    pub item: EgressItemDto,

    pub list_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EgressReviewItemDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        harbor_id: impl Into<String>,
        harbor_slug: impl Into<String>,
        item: EgressItemDto,
        list_name: impl Into<String>,
    ) -> Self {
        Self {
            author_hint: None,
            harbor_id: harbor_id.into(),
            harbor_slug: harbor_slug.into(),
            item,
            list_name: list_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EgressReviewItemDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("author_hint")?;
        let field_1 = fields.required("harbor_id")?;
        let field_2 = fields.required("harbor_slug")?;
        let field_3 = fields.required("item")?;
        let field_4 = fields.required("list_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            author_hint: field_0,
            harbor_id: field_1,
            harbor_slug: field_2,
            item: field_3,
            list_name: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EgressReviewItemDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "author_hint", &self.author_hint)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("harbor_slug", &self.harbor_slug)?;
        out.put("item", &self.item)?;
        out.put("list_name", &self.list_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EgressReviewItemDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EgressReviewItemDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
