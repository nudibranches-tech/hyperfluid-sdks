// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<DataNoteCode>))]
public readonly partial record struct DataNoteCode(string Value) : IStringEnum<DataNoteCode>
{
    /// <summary><c>field_added</c></summary>
    public static DataNoteCode FieldAdded { get; } = new("field_added");

    /// <summary><c>field_added_required</c></summary>
    public static DataNoteCode FieldAddedRequired { get; } = new("field_added_required");

    /// <summary><c>field_removed</c></summary>
    public static DataNoteCode FieldRemoved { get; } = new("field_removed");

    /// <summary><c>entity_added</c></summary>
    public static DataNoteCode EntityAdded { get; } = new("entity_added");

    /// <summary><c>entity_removed</c></summary>
    public static DataNoteCode EntityRemoved { get; } = new("entity_removed");

    /// <summary><c>state_removed</c></summary>
    public static DataNoteCode StateRemoved { get; } = new("state_removed");

    /// <summary><c>app_missing</c></summary>
    public static DataNoteCode AppMissing { get; } = new("app_missing");

    /// <summary><c>will_reset</c></summary>
    public static DataNoteCode WillReset { get; } = new("will_reset");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "field_added"
                or "field_added_required"
                or "field_removed"
                or "entity_added"
                or "entity_removed"
                or "state_removed"
                or "app_missing"
                or "will_reset";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>field_added</c></summary>
        public const string FieldAdded = "field_added";

        /// <summary><c>field_added_required</c></summary>
        public const string FieldAddedRequired = "field_added_required";

        /// <summary><c>field_removed</c></summary>
        public const string FieldRemoved = "field_removed";

        /// <summary><c>entity_added</c></summary>
        public const string EntityAdded = "entity_added";

        /// <summary><c>entity_removed</c></summary>
        public const string EntityRemoved = "entity_removed";

        /// <summary><c>state_removed</c></summary>
        public const string StateRemoved = "state_removed";

        /// <summary><c>app_missing</c></summary>
        public const string AppMissing = "app_missing";

        /// <summary><c>will_reset</c></summary>
        public const string WillReset = "will_reset";
    }

    static DataNoteCode IStringEnum<DataNoteCode>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator DataNoteCode(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
