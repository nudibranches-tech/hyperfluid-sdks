// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Which kind of principal a port-forward session runs as.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PortForwardPrincipalKind>))]
public readonly partial record struct PortForwardPrincipalKind(string Value) : IStringEnum<PortForwardPrincipalKind>
{
    /// <summary><c>user</c></summary>
    public static PortForwardPrincipalKind User { get; } = new("user");

    /// <summary><c>service_account</c></summary>
    public static PortForwardPrincipalKind ServiceAccount { get; } = new("service_account");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "user" or "service_account";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>user</c></summary>
        public const string User = "user";

        /// <summary><c>service_account</c></summary>
        public const string ServiceAccount = "service_account";
    }

    static PortForwardPrincipalKind IStringEnum<PortForwardPrincipalKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PortForwardPrincipalKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
