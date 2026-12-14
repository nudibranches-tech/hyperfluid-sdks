// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What a history row records.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RuleAction>))]
public readonly partial record struct RuleAction(string Value) : IStringEnum<RuleAction>
{
    /// <summary><c>seeded</c></summary>
    public static RuleAction Seeded { get; } = new("seeded");

    /// <summary><c>created</c></summary>
    public static RuleAction Created { get; } = new("created");

    /// <summary><c>updated</c></summary>
    public static RuleAction Updated { get; } = new("updated");

    /// <summary><c>deleted</c></summary>
    public static RuleAction Deleted { get; } = new("deleted");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "seeded" or "created" or "updated" or "deleted";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>seeded</c></summary>
        public const string Seeded = "seeded";

        /// <summary><c>created</c></summary>
        public const string Created = "created";

        /// <summary><c>updated</c></summary>
        public const string Updated = "updated";

        /// <summary><c>deleted</c></summary>
        public const string Deleted = "deleted";
    }

    static RuleAction IStringEnum<RuleAction>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RuleAction(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
