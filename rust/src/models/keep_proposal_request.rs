// this file is @generated
use super::kept_edit::KeptEdit;

/// "Keep" one or more proposed edits (each as the Builder wrote it, or with the person's own
/// words), or "Keep and build".
#[derive(Clone, Debug, Default, PartialEq)]
pub struct KeepProposalRequest {
    /// Keep and build: once the edits are written, the edits not kept are dropped and the
    /// instruction becomes a Plan revision with a Task for it, then a run.
    pub build: Option<bool>,

    /// The edits to keep; every edit still proposed when absent.
    pub edits: Option<Option<Vec<KeptEdit>>>,

    /// The items to keep as the Builder wrote them, by the key their delta names
    /// (`<node>/<kind>/<id>`): what a row of the Change's Spec tab sends. Added to `edits`.
    pub keys: Option<Option<Vec<String>>>,

    /// The proposal's `version` as the person read it. Required to keep every edit (neither
    /// `edits` nor `keys`); when given, a proposal whose edits changed since (a run added some, a
    /// person dropped some) is refused, 409 `proposal_moved`, so nothing the person never saw is
    /// kept, nor dropped by "Keep and build".
    pub version: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KeepProposalRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            build: None,
            edits: None,
            keys: None,
            version: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `build`.
    #[must_use]
    pub fn build(mut self, build: impl Into<bool>) -> Self {
        self.build = Some(build.into());
        self
    }

    /// Sets `edits`.
    #[must_use]
    pub fn edits(mut self, edits: impl Into<Vec<KeptEdit>>) -> Self {
        self.edits = Some(Some(edits.into()));
        self
    }

    /// Sends `edits` as `null`, clearing it.
    #[must_use]
    pub fn clear_edits(mut self) -> Self {
        self.edits = Some(None);
        self
    }

    /// Sets `keys`.
    #[must_use]
    pub fn keys(mut self, keys: impl Into<Vec<String>>) -> Self {
        self.keys = Some(Some(keys.into()));
        self
    }

    /// Sends `keys` as `null`, clearing it.
    #[must_use]
    pub fn clear_keys(mut self) -> Self {
        self.keys = Some(None);
        self
    }

    /// Sets `version`.
    #[must_use]
    pub fn version(mut self, version: impl Into<String>) -> Self {
        self.version = Some(Some(version.into()));
        self
    }

    /// Sends `version` as `null`, clearing it.
    #[must_use]
    pub fn clear_version(mut self) -> Self {
        self.version = Some(None);
        self
    }
}

impl crate::models::codec::Decode for KeepProposalRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("build")?;
        let field_1 = fields.nullable("edits")?;
        let field_2 = fields.nullable("keys")?;
        let field_3 = fields.nullable("version")?;
        let rest = fields.rest()?;
        Ok(Self {
            build: field_0,
            edits: field_1,
            keys: field_2,
            version: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KeepProposalRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "build", &self.build)?;
        crate::models::codec::put_some(out, "edits", &self.edits)?;
        crate::models::codec::put_some(out, "keys", &self.keys)?;
        crate::models::codec::put_some(out, "version", &self.version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KeepProposalRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KeepProposalRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
