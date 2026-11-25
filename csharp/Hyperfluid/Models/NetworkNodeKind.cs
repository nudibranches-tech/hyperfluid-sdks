// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<NetworkNodeKind>))]
public readonly partial record struct NetworkNodeKind(string Value) : IStringEnum<NetworkNodeKind>
{
    /// <summary><c>resource</c></summary>
    public static NetworkNodeKind Resource { get; } = new("resource");

    /// <summary><c>external</c></summary>
    public static NetworkNodeKind External { get; } = new("external");

    /// <summary><c>gateway</c></summary>
    public static NetworkNodeKind Gateway { get; } = new("gateway");

    /// <summary><c>platform</c></summary>
    public static NetworkNodeKind Platform { get; } = new("platform");

    /// <summary><c>restricted</c></summary>
    public static NetworkNodeKind Restricted { get; } = new("restricted");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "resource" or "external" or "gateway" or "platform" or "restricted";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>resource</c></summary>
        public const string Resource = "resource";

        /// <summary><c>external</c></summary>
        public const string External = "external";

        /// <summary><c>gateway</c></summary>
        public const string Gateway = "gateway";

        /// <summary><c>platform</c></summary>
        public const string Platform = "platform";

        /// <summary><c>restricted</c></summary>
        public const string Restricted = "restricted";
    }

    static NetworkNodeKind IStringEnum<NetworkNodeKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator NetworkNodeKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
