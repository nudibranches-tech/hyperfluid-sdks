// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Table verbs every authenticated principal holds on a data dock without a grant. Only <c>all</c> is accepted on update; unset means <c>all</c>.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<DataAccessBaseline>))]
public readonly partial record struct DataAccessBaseline(string Value) : IStringEnum<DataAccessBaseline>
{
    /// <summary><c>none</c></summary>
    public static DataAccessBaseline None { get; } = new("none");

    /// <summary><c>describe</c></summary>
    public static DataAccessBaseline Describe { get; } = new("describe");

    /// <summary><c>select</c></summary>
    public static DataAccessBaseline Select { get; } = new("select");

    /// <summary><c>all</c></summary>
    public static DataAccessBaseline All { get; } = new("all");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "none" or "describe" or "select" or "all";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>none</c></summary>
        public const string None = "none";

        /// <summary><c>describe</c></summary>
        public const string Describe = "describe";

        /// <summary><c>select</c></summary>
        public const string Select = "select";

        /// <summary><c>all</c></summary>
        public const string All = "all";
    }

    static DataAccessBaseline IStringEnum<DataAccessBaseline>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator DataAccessBaseline(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
