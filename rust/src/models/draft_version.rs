// this file is @generated
use super::version_need::VersionNeed;

/// One version of the app the Assistant suggests: what it is for, what it does, the capabilities
/// it adds and what it needs on top of the versions before it.
#[derive(Clone, Debug, PartialEq)]
pub struct DraftVersion {
    /// The slugs of the capabilities it adds.
    pub capabilities: Vec<String>,

    /// What a person can do with it: two or three short phrases.
    pub does: Option<Vec<String>>,

    /// 1, 2 or 3.
    pub n: i32,

    /// What it needs that the versions before it do not have.
    pub needs: Option<Vec<VersionNeed>>,

    pub summary: Option<String>,

    /// What it is for, in a few words.
    pub title: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DraftVersion {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(capabilities: Vec<String>, n: i32, title: impl Into<String>) -> Self {
        Self {
            capabilities,
            does: None,
            n,
            needs: None,
            summary: None,
            title: title.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `does`.
    #[must_use]
    pub fn does(mut self, does: impl Into<Vec<String>>) -> Self {
        self.does = Some(does.into());
        self
    }

    /// Sets `needs`.
    #[must_use]
    pub fn needs(mut self, needs: impl Into<Vec<VersionNeed>>) -> Self {
        self.needs = Some(needs.into());
        self
    }

    /// Sets `summary`.
    #[must_use]
    pub fn summary(mut self, summary: impl Into<String>) -> Self {
        self.summary = Some(summary.into());
        self
    }
}

impl crate::models::codec::Decode for DraftVersion {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("capabilities")?;
        let field_1 = fields.optional("does")?;
        let field_2 = fields.required("n")?;
        let field_3 = fields.optional("needs")?;
        let field_4 = fields.optional("summary")?;
        let field_5 = fields.required("title")?;
        let rest = fields.rest()?;
        Ok(Self {
            capabilities: field_0,
            does: field_1,
            n: field_2,
            needs: field_3,
            summary: field_4,
            title: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DraftVersion {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("capabilities", &self.capabilities)?;
        crate::models::codec::put_some(out, "does", &self.does)?;
        out.put("n", &self.n)?;
        crate::models::codec::put_some(out, "needs", &self.needs)?;
        crate::models::codec::put_some(out, "summary", &self.summary)?;
        out.put("title", &self.title)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DraftVersion {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DraftVersion {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
