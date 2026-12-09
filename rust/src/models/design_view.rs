// this file is @generated
use super::{
    capture_summary::CaptureSummary, design_check::DesignCheck, design_feature::DesignFeature,
    design_role::DesignRole, design_screen::DesignScreen, design_source::DesignSource,
    design_source_option::DesignSourceOption, design_system_fact::DesignSystemFact,
    template_fact::TemplateFact, translation_missing::TranslationMissing,
};

/// The Design tab (`GET …/products/{id}/design`).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DesignView {
    pub capture: Option<CaptureSummary>,

    pub checks: Vec<DesignCheck>,

    pub design_system: Option<DesignSystemFact>,

    /// Pages the last crawl of the app found (Describe what's built); `None`: never crawled.
    pub discovered_pages: Option<i32>,

    pub features: Vec<DesignFeature>,

    /// What went wrong reading the Spec or `yggdrasil.yaml` at that commit.
    pub issues: Vec<String>,

    pub languages: Vec<String>,

    pub roles: Vec<DesignRole>,

    pub screens: Vec<DesignScreen>,

    pub source: DesignSource,

    /// The version bar: the releases, newest first, then the head of `main`.
    pub sources: Vec<DesignSourceOption>,

    pub template: Option<TemplateFact>,

    pub translations: Vec<TranslationMissing>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DesignView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        checks: Vec<DesignCheck>,
        features: Vec<DesignFeature>,
        issues: Vec<String>,
        languages: Vec<String>,
        roles: Vec<DesignRole>,
        screens: Vec<DesignScreen>,
        source: DesignSource,
        sources: Vec<DesignSourceOption>,
        translations: Vec<TranslationMissing>,
    ) -> Self {
        Self {
            capture: None,
            checks,
            design_system: None,
            discovered_pages: None,
            features,
            issues,
            languages,
            roles,
            screens,
            source,
            sources,
            template: None,
            translations,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DesignView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("capture")?;
        let field_1 = fields.required("checks")?;
        let field_2 = fields.optional("design_system")?;
        let field_3 = fields.optional("discovered_pages")?;
        let field_4 = fields.required("features")?;
        let field_5 = fields.required("issues")?;
        let field_6 = fields.required("languages")?;
        let field_7 = fields.required("roles")?;
        let field_8 = fields.required("screens")?;
        let field_9 = fields.required("source")?;
        let field_10 = fields.required("sources")?;
        let field_11 = fields.optional("template")?;
        let field_12 = fields.required("translations")?;
        let rest = fields.rest()?;
        Ok(Self {
            capture: field_0,
            checks: field_1,
            design_system: field_2,
            discovered_pages: field_3,
            features: field_4,
            issues: field_5,
            languages: field_6,
            roles: field_7,
            screens: field_8,
            source: field_9,
            sources: field_10,
            template: field_11,
            translations: field_12,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DesignView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "capture", &self.capture)?;
        out.put("checks", &self.checks)?;
        crate::models::codec::put_some(out, "design_system", &self.design_system)?;
        crate::models::codec::put_some(out, "discovered_pages", &self.discovered_pages)?;
        out.put("features", &self.features)?;
        out.put("issues", &self.issues)?;
        out.put("languages", &self.languages)?;
        out.put("roles", &self.roles)?;
        out.put("screens", &self.screens)?;
        out.put("source", &self.source)?;
        out.put("sources", &self.sources)?;
        crate::models::codec::put_some(out, "template", &self.template)?;
        out.put("translations", &self.translations)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DesignView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DesignView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
