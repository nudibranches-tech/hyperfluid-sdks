// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ConnectionPreset>))]
public readonly partial record struct ConnectionPreset(string Value) : IStringEnum<ConnectionPreset>
{
    /// <summary><c>Google</c></summary>
    public static ConnectionPreset Google { get; } = new("Google");

    /// <summary><c>Microsoft</c></summary>
    public static ConnectionPreset Microsoft { get; } = new("Microsoft");

    /// <summary><c>Apple</c></summary>
    public static ConnectionPreset Apple { get; } = new("Apple");

    /// <summary><c>GitHub</c></summary>
    public static ConnectionPreset GitHub { get; } = new("GitHub");

    /// <summary><c>HyperfluidOrganization</c></summary>
    public static ConnectionPreset HyperfluidOrganization { get; } = new("HyperfluidOrganization");

    /// <summary><c>Oidc</c></summary>
    public static ConnectionPreset Oidc { get; } = new("Oidc");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value is "Google" or "Microsoft" or "Apple" or "GitHub" or "HyperfluidOrganization" or "Oidc";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>Google</c></summary>
        public const string Google = "Google";

        /// <summary><c>Microsoft</c></summary>
        public const string Microsoft = "Microsoft";

        /// <summary><c>Apple</c></summary>
        public const string Apple = "Apple";

        /// <summary><c>GitHub</c></summary>
        public const string GitHub = "GitHub";

        /// <summary><c>HyperfluidOrganization</c></summary>
        public const string HyperfluidOrganization = "HyperfluidOrganization";

        /// <summary><c>Oidc</c></summary>
        public const string Oidc = "Oidc";
    }

    static ConnectionPreset IStringEnum<ConnectionPreset>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ConnectionPreset(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
