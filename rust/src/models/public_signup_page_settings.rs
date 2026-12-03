// this file is @generated
use super::{
    public_signup_size_option::PublicSignupSizeOption, signup_field_mode::SignupFieldMode,
    signup_intended_use_option::SignupIntendedUseOption,
    signup_requester_kind_option::SignupRequesterKindOption,
};

/// The public read the landing, signup and invitation pages make on load.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PublicSignupPageSettings {
    /// Strength of the glow behind the public pages, in percent: 0 draws no
    /// glow, 100 the strongest.
    pub background_intensity: i32,

    /// `#rrggbb` colour of the soft glow behind the public pages, or null for
    /// the theme colour.
    pub background_tint: Option<String>,

    pub intended_use_mode: SignupFieldMode,

    /// The choices of "How do you plan to use the trial?", in display order.
    /// 1 to 5.
    pub intended_use_options: Vec<SignupIntendedUseOption>,

    /// External https images shown after the Hyperfluid logo, in display
    /// order. At most 4, possibly none.
    pub partner_logo_urls: Vec<String>,

    pub requester_kind_mode: SignupFieldMode,

    /// The choices of "You are signing up as", in display order. 1 to 5.
    pub requester_kind_options: Vec<SignupRequesterKindOption>,

    /// The sizes to pick from, in display order. Never empty.
    pub size_options: Vec<PublicSignupSizeOption>,

    pub use_case_mode: SignupFieldMode,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PublicSignupPageSettings {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        background_intensity: i32,
        intended_use_mode: impl Into<SignupFieldMode>,
        intended_use_options: Vec<SignupIntendedUseOption>,
        partner_logo_urls: Vec<String>,
        requester_kind_mode: impl Into<SignupFieldMode>,
        requester_kind_options: Vec<SignupRequesterKindOption>,
        size_options: Vec<PublicSignupSizeOption>,
        use_case_mode: impl Into<SignupFieldMode>,
    ) -> Self {
        Self {
            background_intensity,
            background_tint: None,
            intended_use_mode: intended_use_mode.into(),
            intended_use_options,
            partner_logo_urls,
            requester_kind_mode: requester_kind_mode.into(),
            requester_kind_options,
            size_options,
            use_case_mode: use_case_mode.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PublicSignupPageSettings {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("background_intensity")?;
        let field_1 = fields.optional("background_tint")?;
        let field_2 = fields.required("intended_use_mode")?;
        let field_3 = fields.required("intended_use_options")?;
        let field_4 = fields.required("partner_logo_urls")?;
        let field_5 = fields.required("requester_kind_mode")?;
        let field_6 = fields.required("requester_kind_options")?;
        let field_7 = fields.required("size_options")?;
        let field_8 = fields.required("use_case_mode")?;
        let rest = fields.rest()?;
        Ok(Self {
            background_intensity: field_0,
            background_tint: field_1,
            intended_use_mode: field_2,
            intended_use_options: field_3,
            partner_logo_urls: field_4,
            requester_kind_mode: field_5,
            requester_kind_options: field_6,
            size_options: field_7,
            use_case_mode: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PublicSignupPageSettings {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("background_intensity", &self.background_intensity)?;
        crate::models::codec::put_some(out, "background_tint", &self.background_tint)?;
        out.put("intended_use_mode", &self.intended_use_mode)?;
        out.put("intended_use_options", &self.intended_use_options)?;
        out.put("partner_logo_urls", &self.partner_logo_urls)?;
        out.put("requester_kind_mode", &self.requester_kind_mode)?;
        out.put("requester_kind_options", &self.requester_kind_options)?;
        out.put("size_options", &self.size_options)?;
        out.put("use_case_mode", &self.use_case_mode)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PublicSignupPageSettings {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PublicSignupPageSettings {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
