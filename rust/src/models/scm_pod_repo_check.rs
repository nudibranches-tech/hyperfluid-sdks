// this file is @generated
use super::scm_pod_state::ScmPodState;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ScmPodRepoCheck {
    pub dir: String,

    pub state: ScmPodState,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ScmPodRepoCheck {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(dir: impl Into<String>, state: impl Into<ScmPodState>) -> Self {
        Self {
            dir: dir.into(),
            state: state.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ScmPodRepoCheck {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("dir")?;
        let field_1 = fields.required("state")?;
        let rest = fields.rest()?;
        Ok(Self {
            dir: field_0,
            state: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ScmPodRepoCheck {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("dir", &self.dir)?;
        out.put("state", &self.state)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ScmPodRepoCheck {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ScmPodRepoCheck {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
