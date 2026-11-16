// this file is @generated
use super::{scm_pod_repo_check::ScmPodRepoCheck, scm_pod_state::ScmPodState};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ScmPodCheck {
    /// The image has the `gh`/`glab` shim that re-reads the token file.
    pub image_has_token_shim: bool,

    pub repositories: Vec<ScmPodRepoCheck>,

    pub state: ScmPodState,

    /// Whether the token in the pod is the stored one. `None` for a minted
    /// token, or when the pod could not say.
    pub token_current: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ScmPodCheck {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        image_has_token_shim: bool,
        repositories: Vec<ScmPodRepoCheck>,
        state: impl Into<ScmPodState>,
    ) -> Self {
        Self {
            image_has_token_shim,
            repositories,
            state: state.into(),
            token_current: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ScmPodCheck {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("image_has_token_shim")?;
        let field_1 = fields.required("repositories")?;
        let field_2 = fields.required("state")?;
        let field_3 = fields.optional("token_current")?;
        let rest = fields.rest()?;
        Ok(Self {
            image_has_token_shim: field_0,
            repositories: field_1,
            state: field_2,
            token_current: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ScmPodCheck {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("image_has_token_shim", &self.image_has_token_shim)?;
        out.put("repositories", &self.repositories)?;
        out.put("state", &self.state)?;
        crate::models::codec::put_some(out, "token_current", &self.token_current)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ScmPodCheck {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ScmPodCheck {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
