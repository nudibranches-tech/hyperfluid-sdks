// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// A table verb; declaration order is the order verb lists are emitted in.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<DataVerb>))]
public readonly partial record struct DataVerb(string Value) : IStringEnum<DataVerb>
{
    /// <summary><c>describe</c></summary>
    public static DataVerb Describe { get; } = new("describe");

    /// <summary><c>select</c></summary>
    public static DataVerb Select { get; } = new("select");

    /// <summary><c>insert</c></summary>
    public static DataVerb Insert { get; } = new("insert");

    /// <summary><c>update</c></summary>
    public static DataVerb Update { get; } = new("update");

    /// <summary><c>delete</c></summary>
    public static DataVerb Delete { get; } = new("delete");

    /// <summary><c>annotate</c></summary>
    public static DataVerb Annotate { get; } = new("annotate");

    /// <summary><c>alter</c></summary>
    public static DataVerb Alter { get; } = new("alter");

    /// <summary><c>create</c></summary>
    public static DataVerb Create { get; } = new("create");

    /// <summary><c>drop</c></summary>
    public static DataVerb Drop { get; } = new("drop");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "describe"
                or "select"
                or "insert"
                or "update"
                or "delete"
                or "annotate"
                or "alter"
                or "create"
                or "drop";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>describe</c></summary>
        public const string Describe = "describe";

        /// <summary><c>select</c></summary>
        public const string Select = "select";

        /// <summary><c>insert</c></summary>
        public const string Insert = "insert";

        /// <summary><c>update</c></summary>
        public const string Update = "update";

        /// <summary><c>delete</c></summary>
        public const string Delete = "delete";

        /// <summary><c>annotate</c></summary>
        public const string Annotate = "annotate";

        /// <summary><c>alter</c></summary>
        public const string Alter = "alter";

        /// <summary><c>create</c></summary>
        public const string Create = "create";

        /// <summary><c>drop</c></summary>
        public const string Drop = "drop";
    }

    static DataVerb IStringEnum<DataVerb>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator DataVerb(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
