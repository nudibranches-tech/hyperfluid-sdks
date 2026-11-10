// this file is @generated

/// One selector, matching a query against a group.
///
/// Every criterion is optional and they combine with AND. A selector with no
/// criterion at all matches everything, which is what makes the catch-all
/// work — and why a user-authored one would swallow every selector after it.
#[derive(Clone, Debug, PartialEq)]
pub struct TrinoResourceGroupSelector {
    /// Tags the query must carry, all of them.
    pub client_tags: Option<Vec<String>>,

    /// Dotted path of the group queries matching this selector are assigned to.
    pub group: String,

    /// `SELECT`, `INSERT`, `DELETE`, `DESCRIBE`, `EXPLAIN`, `DATA_DEFINITION`.
    pub query_type: Option<String>,

    /// Java regex over the client-declared source string.
    pub source: Option<String>,

    /// Java regex over the submitting principal. The only *authenticated*
    /// criterion here, and therefore the only one that is a fact rather than a
    /// claim: `source` and `client_tags` are set by the caller.
    pub user: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TrinoResourceGroupSelector {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(group: impl Into<String>) -> Self {
        Self {
            client_tags: None,
            group: group.into(),
            query_type: None,
            source: None,
            user: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `client_tags`.
    #[must_use]
    pub fn client_tags(mut self, client_tags: impl Into<Vec<String>>) -> Self {
        self.client_tags = Some(client_tags.into());
        self
    }

    /// Sets `query_type`.
    #[must_use]
    pub fn query_type(mut self, query_type: impl Into<String>) -> Self {
        self.query_type = Some(query_type.into());
        self
    }

    /// Sets `source`.
    #[must_use]
    pub fn source(mut self, source: impl Into<String>) -> Self {
        self.source = Some(source.into());
        self
    }

    /// Sets `user`.
    #[must_use]
    pub fn user(mut self, user: impl Into<String>) -> Self {
        self.user = Some(user.into());
        self
    }
}

impl crate::models::codec::Decode for TrinoResourceGroupSelector {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("clientTags")?;
        let field_1 = fields.required("group")?;
        let field_2 = fields.optional("queryType")?;
        let field_3 = fields.optional("source")?;
        let field_4 = fields.optional("user")?;
        let rest = fields.rest()?;
        Ok(Self {
            client_tags: field_0,
            group: field_1,
            query_type: field_2,
            source: field_3,
            user: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TrinoResourceGroupSelector {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "clientTags", &self.client_tags)?;
        out.put("group", &self.group)?;
        crate::models::codec::put_some(out, "queryType", &self.query_type)?;
        crate::models::codec::put_some(out, "source", &self.source)?;
        crate::models::codec::put_some(out, "user", &self.user)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TrinoResourceGroupSelector {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TrinoResourceGroupSelector {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
