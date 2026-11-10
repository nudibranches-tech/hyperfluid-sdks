// this file is @generated

/// Fine-grained or classic PAT. Escape hatch — GitHub App installs are
/// preferred (narrower permissions).
#[derive(Clone, Debug, PartialEq)]
pub struct GithubConnectionCredentialDtoPatVariant {
    pub kind: String,

    /// The token. Org-scoped pools need `manage_runners:org` (classic:
    /// `admin:org`); repo-scoped pools need repo admin.
    pub token: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GithubConnectionCredentialDtoPatVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(token: impl Into<String>) -> Self {
        Self {
            kind: "pat".into(),
            token: token.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for GithubConnectionCredentialDtoPatVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("kind")?;
        let field_1 = fields.required("token")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            token: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for GithubConnectionCredentialDtoPatVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        out.put("token", &self.token)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for GithubConnectionCredentialDtoPatVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for GithubConnectionCredentialDtoPatVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
