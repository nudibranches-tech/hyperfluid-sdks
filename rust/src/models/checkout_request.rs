// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct CheckoutRequest {
    /// Branch to switch to (or create when `create` is true).
    pub branch: String,

    /// Create the branch from the current HEAD instead of switching to an
    /// existing one (`git checkout -b`).
    pub create: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CheckoutRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(branch: impl Into<String>) -> Self {
        Self {
            branch: branch.into(),
            create: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `create`.
    #[must_use]
    pub fn create(mut self, create: impl Into<bool>) -> Self {
        self.create = Some(create.into());
        self
    }
}

impl crate::models::codec::Decode for CheckoutRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("branch")?;
        let field_1 = fields.optional("create")?;
        let rest = fields.rest()?;
        Ok(Self {
            branch: field_0,
            create: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CheckoutRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("branch", &self.branch)?;
        crate::models::codec::put_some(out, "create", &self.create)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CheckoutRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CheckoutRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
