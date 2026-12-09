// this file is @generated
use super::{draft_spec::DraftSpec, next_version::NextVersion, release_mode::ReleaseMode};

/// What a new product starts from (ADR-0060 D13.2, the v4 journey's New product).
#[derive(Clone, Debug, PartialEq)]
pub struct NodeSeed {
    /// The later versions the person chose not to build yet ("Choose a first version"): kept with
    /// the product, out of its Spec, until they ask for them. `spec.versions` holds the version
    /// built now, whose needs become the product's resources.
    pub next_versions: Option<Vec<NextVersion>>,

    pub release_mode: Option<Option<ReleaseMode>>,

    pub spec: DraftSpec,

    /// The reference design: `internal-web-app-python-v3`, the only one offered, and the default
    /// when absent; any other is refused.
    pub template: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl NodeSeed {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(spec: DraftSpec) -> Self {
        Self {
            next_versions: None,
            release_mode: None,
            spec,
            template: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `next_versions`.
    #[must_use]
    pub fn next_versions(mut self, next_versions: impl Into<Vec<NextVersion>>) -> Self {
        self.next_versions = Some(next_versions.into());
        self
    }

    /// Sets `release_mode`.
    #[must_use]
    pub fn release_mode(mut self, release_mode: impl Into<ReleaseMode>) -> Self {
        self.release_mode = Some(Some(release_mode.into()));
        self
    }

    /// Sends `release_mode` as `null`, clearing it.
    #[must_use]
    pub fn clear_release_mode(mut self) -> Self {
        self.release_mode = Some(None);
        self
    }

    /// Sets `template`.
    #[must_use]
    pub fn template(mut self, template: impl Into<String>) -> Self {
        self.template = Some(Some(template.into()));
        self
    }

    /// Sends `template` as `null`, clearing it.
    #[must_use]
    pub fn clear_template(mut self) -> Self {
        self.template = Some(None);
        self
    }
}

impl crate::models::codec::Decode for NodeSeed {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("next_versions")?;
        let field_1 = fields.nullable("release_mode")?;
        let field_2 = fields.required("spec")?;
        let field_3 = fields.nullable("template")?;
        let rest = fields.rest()?;
        Ok(Self {
            next_versions: field_0,
            release_mode: field_1,
            spec: field_2,
            template: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for NodeSeed {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "next_versions", &self.next_versions)?;
        crate::models::codec::put_some(out, "release_mode", &self.release_mode)?;
        out.put("spec", &self.spec)?;
        crate::models::codec::put_some(out, "template", &self.template)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for NodeSeed {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for NodeSeed {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
