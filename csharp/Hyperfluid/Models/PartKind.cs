// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PartKind>))]
public readonly partial record struct PartKind(string Value) : IStringEnum<PartKind>
{
    /// <summary><c>service</c></summary>
    public static PartKind Service { get; } = new("service");

    /// <summary><c>job</c></summary>
    public static PartKind Job { get; } = new("job");

    /// <summary><c>web</c></summary>
    public static PartKind Web { get; } = new("web");

    /// <summary><c>database</c></summary>
    public static PartKind Database { get; } = new("database");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "service" or "job" or "web" or "database";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>service</c></summary>
        public const string Service = "service";

        /// <summary><c>job</c></summary>
        public const string Job = "job";

        /// <summary><c>web</c></summary>
        public const string Web = "web";

        /// <summary><c>database</c></summary>
        public const string Database = "database";
    }

    static PartKind IStringEnum<PartKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PartKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
