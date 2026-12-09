// this file is @generated
use super::{template_part::TemplatePart, template_resource::TemplateResource};

/// The starting architecture of a new product (glossary: Template).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct Template {
    /// `internal-web-app-python-v3`.
    pub id: String,

    /// "Internal web app (Python) 3".
    pub name: String,

    pub parts: Vec<TemplatePart>,

    /// The platform resources the template starts a product with, one per environment (template
    /// 3: a PostgreSQL database and a bucket); empty for a template keeping SQLite on a volume.
    pub resources: Option<Vec<TemplateResource>>,

    /// The template signs people in: Access items can be enforced.
    pub sign_in: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Template {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        id: impl Into<String>,
        name: impl Into<String>,
        parts: Vec<TemplatePart>,
        sign_in: bool,
    ) -> Self {
        Self {
            id: id.into(),
            name: name.into(),
            parts,
            resources: None,
            sign_in,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Template {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("id")?;
        let field_1 = fields.required("name")?;
        let field_2 = fields.required("parts")?;
        let field_3 = fields.optional("resources")?;
        let field_4 = fields.required("sign_in")?;
        let rest = fields.rest()?;
        Ok(Self {
            id: field_0,
            name: field_1,
            parts: field_2,
            resources: field_3,
            sign_in: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Template {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("id", &self.id)?;
        out.put("name", &self.name)?;
        out.put("parts", &self.parts)?;
        crate::models::codec::put_some(out, "resources", &self.resources)?;
        out.put("sign_in", &self.sign_in)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Template {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Template {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
