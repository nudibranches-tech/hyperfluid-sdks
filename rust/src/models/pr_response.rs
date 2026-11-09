// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PrResponse {
    /// Branch the changes were pushed to.
    pub branch: String,

    /// PR number, parsed from the URL (`…/pull/{number}`, `…/pulls/{number}`, or
    /// `…/-/merge_requests/{number}`, which on GitLab is the per-project `iid`).
    /// `None` when the forge answered with a URL in an unexpected shape.
    pub number: Option<i64>,

    /// PR state at creation time. Always `OPEN` for a freshly created PR; the
    /// live state is fetched separately via the PR list.
    pub state: String,

    /// Web URL of the pull request the pod opened, or of the merge request on
    /// GitLab.
    pub url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PrResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        branch: impl Into<String>,
        state: impl Into<String>,
        url: impl Into<String>,
    ) -> Self {
        Self {
            branch: branch.into(),
            number: None,
            state: state.into(),
            url: url.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PrResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("branch")?;
        let field_1 = fields.optional("number")?;
        let field_2 = fields.required("state")?;
        let field_3 = fields.required("url")?;
        let rest = fields.rest()?;
        Ok(Self {
            branch: field_0,
            number: field_1,
            state: field_2,
            url: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PrResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("branch", &self.branch)?;
        crate::models::codec::put_some(out, "number", &self.number)?;
        out.put("state", &self.state)?;
        out.put("url", &self.url)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PrResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PrResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
