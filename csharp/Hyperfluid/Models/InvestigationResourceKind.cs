// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The kind of resource an investigation's evidence or fix points at.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<InvestigationResourceKind>))]
public readonly partial record struct InvestigationResourceKind(string Value) : IStringEnum<InvestigationResourceKind>
{
    /// <summary><c>container_app</c></summary>
    public static InvestigationResourceKind ContainerApp { get; } = new("container_app");

    /// <summary><c>managed_postgresql</c></summary>
    public static InvestigationResourceKind ManagedPostgresql { get; } = new("managed_postgresql");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "container_app" or "managed_postgresql";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>container_app</c></summary>
        public const string ContainerApp = "container_app";

        /// <summary><c>managed_postgresql</c></summary>
        public const string ManagedPostgresql = "managed_postgresql";
    }

    static InvestigationResourceKind IStringEnum<InvestigationResourceKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator InvestigationResourceKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
