// this file is @generated
use super::waiting_kind::WaitingKind;

/// A Build waiting for a runner: why, in the scheduler's or the runner's own words, and since when.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BuildWaiting {
    /// "0/3 nodes: Insufficient memory", "0/1 runner pod(s) ready", "1 of 1 runners online".
    pub detail: Option<String>,

    pub kind: WaitingKind,

    /// The runner the detail is about.
    pub runner: Option<String>,

    /// When the Build was asked of the build repository.
    pub since: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BuildWaiting {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(kind: impl Into<WaitingKind>, since: chrono::DateTime<chrono::Utc>) -> Self {
        Self {
            detail: None,
            kind: kind.into(),
            runner: None,
            since,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BuildWaiting {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("detail")?;
        let field_1 = fields.required("kind")?;
        let field_2 = fields.optional("runner")?;
        let field_3 = fields.required("since")?;
        let rest = fields.rest()?;
        Ok(Self {
            detail: field_0,
            kind: field_1,
            runner: field_2,
            since: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BuildWaiting {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "detail", &self.detail)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "runner", &self.runner)?;
        out.put("since", &self.since)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BuildWaiting {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BuildWaiting {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
