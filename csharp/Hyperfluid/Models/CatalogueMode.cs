// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Whether the catalogue drives placement (ADR-0056 D8). One switch, from the
/// Helm value <c>volumeStorage.catalogue</c>, read by the operator, the console
/// and the cockpit.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<CatalogueMode>))]
public readonly partial record struct CatalogueMode(string Value) : IStringEnum<CatalogueMode>
{
    /// <summary><c>Off</c></summary>
    public static CatalogueMode Off { get; } = new("Off");

    /// <summary><c>Enforced</c></summary>
    public static CatalogueMode Enforced { get; } = new("Enforced");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "Off" or "Enforced";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>Off</c></summary>
        public const string Off = "Off";

        /// <summary><c>Enforced</c></summary>
        public const string Enforced = "Enforced";
    }

    static CatalogueMode IStringEnum<CatalogueMode>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator CatalogueMode(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
