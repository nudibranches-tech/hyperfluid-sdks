// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// East-west posture of a harbor, surfaced to the UI so the topology page can
/// frame ServiceLinks as enforced (<c>strict</c>) or additive (<c>lenient</c>). Mirrors
/// <c>HarborSpec::network_isolation</c> on the Harbor CRD.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<NetworkIsolationView>))]
public readonly partial record struct NetworkIsolationView(string Value) : IStringEnum<NetworkIsolationView>
{
    /// <summary><c>lenient</c></summary>
    public static NetworkIsolationView Lenient { get; } = new("lenient");

    /// <summary><c>strict</c></summary>
    public static NetworkIsolationView Strict { get; } = new("strict");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "lenient" or "strict";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>lenient</c></summary>
        public const string Lenient = "lenient";

        /// <summary><c>strict</c></summary>
        public const string Strict = "strict";
    }

    static NetworkIsolationView IStringEnum<NetworkIsolationView>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator NetworkIsolationView(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
