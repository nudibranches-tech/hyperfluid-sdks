// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Which external identity provider a broker federates to.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<IdentityProviderKind>))]
public readonly partial record struct IdentityProviderKind(string Value) : IStringEnum<IdentityProviderKind>
{
    /// <summary><c>github</c></summary>
    public static IdentityProviderKind Github { get; } = new("github");

    /// <summary><c>google</c></summary>
    public static IdentityProviderKind Google { get; } = new("google");

    /// <summary><c>oidc</c></summary>
    public static IdentityProviderKind Oidc { get; } = new("oidc");

    /// <summary><c>saml</c></summary>
    public static IdentityProviderKind Saml { get; } = new("saml");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "github" or "google" or "oidc" or "saml";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>github</c></summary>
        public const string Github = "github";

        /// <summary><c>google</c></summary>
        public const string Google = "google";

        /// <summary><c>oidc</c></summary>
        public const string Oidc = "oidc";

        /// <summary><c>saml</c></summary>
        public const string Saml = "saml";
    }

    static IdentityProviderKind IStringEnum<IdentityProviderKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator IdentityProviderKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
