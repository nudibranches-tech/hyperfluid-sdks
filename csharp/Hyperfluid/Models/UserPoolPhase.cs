// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<UserPoolPhase>))]
public readonly partial record struct UserPoolPhase(string Value) : IStringEnum<UserPoolPhase>
{
    /// <summary><c>Provisioning</c></summary>
    public static UserPoolPhase Provisioning { get; } = new("Provisioning");

    /// <summary><c>Ready</c></summary>
    public static UserPoolPhase Ready { get; } = new("Ready");

    /// <summary><c>PolicyDenied</c></summary>
    public static UserPoolPhase PolicyDenied { get; } = new("PolicyDenied");

    /// <summary><c>Error</c></summary>
    public static UserPoolPhase Error { get; } = new("Error");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "Provisioning" or "Ready" or "PolicyDenied" or "Error";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>Provisioning</c></summary>
        public const string Provisioning = "Provisioning";

        /// <summary><c>Ready</c></summary>
        public const string Ready = "Ready";

        /// <summary><c>PolicyDenied</c></summary>
        public const string PolicyDenied = "PolicyDenied";

        /// <summary><c>Error</c></summary>
        public const string Error = "Error";
    }

    static UserPoolPhase IStringEnum<UserPoolPhase>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator UserPoolPhase(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
