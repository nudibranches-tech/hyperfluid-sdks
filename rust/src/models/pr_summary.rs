// this file is @generated
use super::pr_checks::PrChecks;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PrSummary {
    pub checks: PrChecks,

    /// Whether this PR was opened from a Hyperfluid workstation (branch prefix
    /// `hf/`), so the UI can surface "your" PRs first.
    pub from_workstation: bool,

    /// Source branch (`headRefName`).
    pub head_ref: String,

    pub number: i64,

    /// `OPEN`, `MERGED`, or `CLOSED`: GitHub's uppercase state, which the other
    /// providers' arms map onto so the UI reads one vocabulary. A GitLab merge
    /// request GitLab is merging right now (`locked`) reports `OPEN`.
    pub state: String,

    pub title: String,

    pub url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PrSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        checks: impl Into<PrChecks>,
        from_workstation: bool,
        head_ref: impl Into<String>,
        number: i64,
        state: impl Into<String>,
        title: impl Into<String>,
        url: impl Into<String>,
    ) -> Self {
        Self {
            checks: checks.into(),
            from_workstation,
            head_ref: head_ref.into(),
            number,
            state: state.into(),
            title: title.into(),
            url: url.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PrSummary {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("checks")?;
        let field_1 = fields.required("from_workstation")?;
        let field_2 = fields.required("head_ref")?;
        let field_3 = fields.required("number")?;
        let field_4 = fields.required("state")?;
        let field_5 = fields.required("title")?;
        let field_6 = fields.required("url")?;
        let rest = fields.rest()?;
        Ok(Self {
            checks: field_0,
            from_workstation: field_1,
            head_ref: field_2,
            number: field_3,
            state: field_4,
            title: field_5,
            url: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PrSummary {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("checks", &self.checks)?;
        out.put("from_workstation", &self.from_workstation)?;
        out.put("head_ref", &self.head_ref)?;
        out.put("number", &self.number)?;
        out.put("state", &self.state)?;
        out.put("title", &self.title)?;
        out.put("url", &self.url)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PrSummary {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PrSummary {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
