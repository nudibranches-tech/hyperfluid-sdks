// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The kind of traffic an edge carries, computed on the nodes the caller sees,
/// so it never reveals what a hidden end is. Clients decode it tolerantly.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<EdgeClass>))]
public readonly partial record struct EdgeClass(string Value) : IStringEnum<EdgeClass>
{
    /// <summary><c>between_apps</c></summary>
    public static EdgeClass BetweenApps { get; } = new("between_apps");

    /// <summary><c>public_entry</c></summary>
    public static EdgeClass PublicEntry { get; } = new("public_entry");

    /// <summary><c>internet_egress</c></summary>
    public static EdgeClass InternetEgress { get; } = new("internet_egress");

    /// <summary><c>platform</c></summary>
    public static EdgeClass Platform { get; } = new("platform");

    /// <summary><c>restricted</c></summary>
    public static EdgeClass Restricted { get; } = new("restricted");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "between_apps" or "public_entry" or "internet_egress" or "platform" or "restricted";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>between_apps</c></summary>
        public const string BetweenApps = "between_apps";

        /// <summary><c>public_entry</c></summary>
        public const string PublicEntry = "public_entry";

        /// <summary><c>internet_egress</c></summary>
        public const string InternetEgress = "internet_egress";

        /// <summary><c>platform</c></summary>
        public const string Platform = "platform";

        /// <summary><c>restricted</c></summary>
        public const string Restricted = "restricted";
    }

    static EdgeClass IStringEnum<EdgeClass>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator EdgeClass(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
