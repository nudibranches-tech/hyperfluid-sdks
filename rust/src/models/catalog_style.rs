// this file is @generated
use super::{
    contrast_pair::ContrastPair, contrast_report::ContrastReport, font_option::FontOption,
    style_defaults::StyleDefaults, style_draft::StyleDraft, style_editors::StyleEditors,
    style_version_summary::StyleVersionSummary,
};

/// The Style of a catalog. `revision` 0 means no row yet: the first write creates it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CatalogStyle {
    pub can_edit_style: bool,

    pub can_name_editors: bool,

    pub contrast: ContrastReport,

    pub contrast_pairs: Vec<ContrastPair>,

    pub defaults: StyleDefaults,

    pub draft: Option<StyleDraft>,

    pub editors: StyleEditors,

    pub fonts: Vec<FontOption>,

    pub published: Option<StyleVersionSummary>,

    pub revision: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CatalogStyle {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        can_edit_style: bool,
        can_name_editors: bool,
        contrast: ContrastReport,
        contrast_pairs: Vec<ContrastPair>,
        defaults: StyleDefaults,
        editors: StyleEditors,
        fonts: Vec<FontOption>,
        revision: i32,
    ) -> Self {
        Self {
            can_edit_style,
            can_name_editors,
            contrast,
            contrast_pairs,
            defaults,
            draft: None,
            editors,
            fonts,
            published: None,
            revision,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CatalogStyle {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("can_edit_style")?;
        let field_1 = fields.required("can_name_editors")?;
        let field_2 = fields.required("contrast")?;
        let field_3 = fields.required("contrast_pairs")?;
        let field_4 = fields.required("defaults")?;
        let field_5 = fields.optional("draft")?;
        let field_6 = fields.required("editors")?;
        let field_7 = fields.required("fonts")?;
        let field_8 = fields.optional("published")?;
        let field_9 = fields.required("revision")?;
        let rest = fields.rest()?;
        Ok(Self {
            can_edit_style: field_0,
            can_name_editors: field_1,
            contrast: field_2,
            contrast_pairs: field_3,
            defaults: field_4,
            draft: field_5,
            editors: field_6,
            fonts: field_7,
            published: field_8,
            revision: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CatalogStyle {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("can_edit_style", &self.can_edit_style)?;
        out.put("can_name_editors", &self.can_name_editors)?;
        out.put("contrast", &self.contrast)?;
        out.put("contrast_pairs", &self.contrast_pairs)?;
        out.put("defaults", &self.defaults)?;
        crate::models::codec::put_some(out, "draft", &self.draft)?;
        out.put("editors", &self.editors)?;
        out.put("fonts", &self.fonts)?;
        crate::models::codec::put_some(out, "published", &self.published)?;
        out.put("revision", &self.revision)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CatalogStyle {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CatalogStyle {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
