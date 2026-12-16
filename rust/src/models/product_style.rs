// this file is @generated
use super::style_apply_ref::StyleApplyRef;

/// Where a product stands against the catalog Style, read from its `main`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ProductStyle {
    /// The version whose `theme.css` is on `main`, byte for byte (D5).
    pub applied: Option<i32>,

    /// The newest published version.
    pub latest: Option<i32>,

    pub open_change: Option<StyleApplyRef>,

    /// `theme.css` is on `main` and is no published version (edited, or its header forged).
    pub theme_modified: bool,

    /// The design system of the product, as `yggdrasil.yaml` names it (`yggdrasil-ui@1.1`).
    pub ui_version: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ProductStyle {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(theme_modified: bool) -> Self {
        Self {
            applied: None,
            latest: None,
            open_change: None,
            theme_modified,
            ui_version: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ProductStyle {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("applied")?;
        let field_1 = fields.optional("latest")?;
        let field_2 = fields.optional("open_change")?;
        let field_3 = fields.required("theme_modified")?;
        let field_4 = fields.optional("ui_version")?;
        let rest = fields.rest()?;
        Ok(Self {
            applied: field_0,
            latest: field_1,
            open_change: field_2,
            theme_modified: field_3,
            ui_version: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ProductStyle {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "applied", &self.applied)?;
        crate::models::codec::put_some(out, "latest", &self.latest)?;
        crate::models::codec::put_some(out, "open_change", &self.open_change)?;
        out.put("theme_modified", &self.theme_modified)?;
        crate::models::codec::put_some(out, "ui_version", &self.ui_version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ProductStyle {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ProductStyle {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
