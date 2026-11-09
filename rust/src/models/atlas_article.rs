// this file is @generated
use super::atlas_verification::AtlasVerification;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AtlasArticle {
    pub aliases: Option<Vec<String>>,

    pub capability_ids: Vec<String>,

    pub id: String,

    pub kind: String,

    pub locale: String,

    pub path: String,

    pub personas: Vec<String>,

    pub reading_minutes: i32,

    pub related: Vec<String>,

    pub route_refs: Option<Vec<String>>,

    pub services: Vec<String>,

    pub source_paths: Vec<String>,

    pub summary: String,

    pub title: String,

    pub verification: AtlasVerification,

    pub markdown: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AtlasArticle {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        capability_ids: Vec<String>,
        id: impl Into<String>,
        kind: impl Into<String>,
        locale: impl Into<String>,
        path: impl Into<String>,
        personas: Vec<String>,
        reading_minutes: i32,
        related: Vec<String>,
        services: Vec<String>,
        source_paths: Vec<String>,
        summary: impl Into<String>,
        title: impl Into<String>,
        verification: AtlasVerification,
        markdown: impl Into<String>,
    ) -> Self {
        Self {
            aliases: None,
            capability_ids,
            id: id.into(),
            kind: kind.into(),
            locale: locale.into(),
            path: path.into(),
            personas,
            reading_minutes,
            related,
            route_refs: None,
            services,
            source_paths,
            summary: summary.into(),
            title: title.into(),
            verification,
            markdown: markdown.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AtlasArticle {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("aliases")?;
        let field_1 = fields.required("capability_ids")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.required("kind")?;
        let field_4 = fields.required("locale")?;
        let field_5 = fields.required("path")?;
        let field_6 = fields.required("personas")?;
        let field_7 = fields.required("reading_minutes")?;
        let field_8 = fields.required("related")?;
        let field_9 = fields.optional("route_refs")?;
        let field_10 = fields.required("services")?;
        let field_11 = fields.required("source_paths")?;
        let field_12 = fields.required("summary")?;
        let field_13 = fields.required("title")?;
        let field_14 = fields.required("verification")?;
        let field_15 = fields.required("markdown")?;
        let rest = fields.rest()?;
        Ok(Self {
            aliases: field_0,
            capability_ids: field_1,
            id: field_2,
            kind: field_3,
            locale: field_4,
            path: field_5,
            personas: field_6,
            reading_minutes: field_7,
            related: field_8,
            route_refs: field_9,
            services: field_10,
            source_paths: field_11,
            summary: field_12,
            title: field_13,
            verification: field_14,
            markdown: field_15,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AtlasArticle {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "aliases", &self.aliases)?;
        out.put("capability_ids", &self.capability_ids)?;
        out.put("id", &self.id)?;
        out.put("kind", &self.kind)?;
        out.put("locale", &self.locale)?;
        out.put("path", &self.path)?;
        out.put("personas", &self.personas)?;
        out.put("reading_minutes", &self.reading_minutes)?;
        out.put("related", &self.related)?;
        crate::models::codec::put_some(out, "route_refs", &self.route_refs)?;
        out.put("services", &self.services)?;
        out.put("source_paths", &self.source_paths)?;
        out.put("summary", &self.summary)?;
        out.put("title", &self.title)?;
        out.put("verification", &self.verification)?;
        out.put("markdown", &self.markdown)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AtlasArticle {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AtlasArticle {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
