// this file is @generated

/// The render of a crawled page: `GET …/builds/{build_id}/renders/{screen}/default/{width}.png`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PageRender {
    pub build_id: uuid::Uuid,

    pub dom_hash: Option<String>,

    /// The page's slot in the crawl (`p01`), the render's screen.
    pub screen: String,

    pub width: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PageRender {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(build_id: uuid::Uuid, screen: impl Into<String>, width: i32) -> Self {
        Self {
            build_id,
            dom_hash: None,
            screen: screen.into(),
            width,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PageRender {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("build_id")?;
        let field_1 = fields.optional("dom_hash")?;
        let field_2 = fields.required("screen")?;
        let field_3 = fields.required("width")?;
        let rest = fields.rest()?;
        Ok(Self {
            build_id: field_0,
            dom_hash: field_1,
            screen: field_2,
            width: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PageRender {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("build_id", &self.build_id)?;
        crate::models::codec::put_some(out, "dom_hash", &self.dom_hash)?;
        out.put("screen", &self.screen)?;
        out.put("width", &self.width)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PageRender {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PageRender {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
