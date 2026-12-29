// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AccountIdentityProvider {
    /// Alias of the provider in the organization's realm, the argument of the `idp_link` account
    /// action.
    pub alias: String,

    pub display_name: String,

    /// The organization's sign-in is enforced through this provider by the
    /// platform administrator: the link cannot be removed.
    pub enforced_by_platform: bool,

    pub linked: bool,

    /// Disabled by the platform while another provider owns the organization's
    /// sign-in: it cannot be linked or used meanwhile.
    pub suspended_by_platform: bool,

    /// The account's username at that provider, when linked.
    pub username: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccountIdentityProvider {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        alias: impl Into<String>,
        display_name: impl Into<String>,
        enforced_by_platform: bool,
        linked: bool,
        suspended_by_platform: bool,
    ) -> Self {
        Self {
            alias: alias.into(),
            display_name: display_name.into(),
            enforced_by_platform,
            linked,
            suspended_by_platform,
            username: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AccountIdentityProvider {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("alias")?;
        let field_1 = fields.required("display_name")?;
        let field_2 = fields.required("enforced_by_platform")?;
        let field_3 = fields.required("linked")?;
        let field_4 = fields.required("suspended_by_platform")?;
        let field_5 = fields.optional("username")?;
        let rest = fields.rest()?;
        Ok(Self {
            alias: field_0,
            display_name: field_1,
            enforced_by_platform: field_2,
            linked: field_3,
            suspended_by_platform: field_4,
            username: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AccountIdentityProvider {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("alias", &self.alias)?;
        out.put("display_name", &self.display_name)?;
        out.put("enforced_by_platform", &self.enforced_by_platform)?;
        out.put("linked", &self.linked)?;
        out.put("suspended_by_platform", &self.suspended_by_platform)?;
        crate::models::codec::put_some(out, "username", &self.username)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AccountIdentityProvider {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AccountIdentityProvider {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
