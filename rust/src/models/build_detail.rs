// this file is @generated
use super::{build_view::BuildView, log_section::LogSection, tested_item::TestedItem};

/// A Build as the Code tab and the test drawer show it: its tests bound to the Spec items they
/// prove, and what of its log the console keeps.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BuildDetail {
    pub build: BuildView,

    /// What went wrong reading the Spec at the built commit (the tests then stay unbound).
    pub issues: Vec<String>,

    /// The items the tests' names bind to.
    pub items: Vec<TestedItem>,

    /// How many lines the kept log has; `None` when the console kept none.
    pub log_lines: Option<i32>,

    /// The kept log's sections; empty when the console kept no log of this Build.
    pub log_sections: Vec<LogSection>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BuildDetail {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        build: BuildView,
        issues: Vec<String>,
        items: Vec<TestedItem>,
        log_sections: Vec<LogSection>,
    ) -> Self {
        Self {
            build,
            issues,
            items,
            log_lines: None,
            log_sections,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BuildDetail {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("build")?;
        let field_1 = fields.required("issues")?;
        let field_2 = fields.required("items")?;
        let field_3 = fields.optional("log_lines")?;
        let field_4 = fields.required("log_sections")?;
        let rest = fields.rest()?;
        Ok(Self {
            build: field_0,
            issues: field_1,
            items: field_2,
            log_lines: field_3,
            log_sections: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BuildDetail {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("build", &self.build)?;
        out.put("issues", &self.issues)?;
        out.put("items", &self.items)?;
        crate::models::codec::put_some(out, "log_lines", &self.log_lines)?;
        out.put("log_sections", &self.log_sections)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BuildDetail {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BuildDetail {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
