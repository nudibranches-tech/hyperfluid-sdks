// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The kinds an in-place edit writes: the functional items the drafted Spec carries, and on the
/// technical half the entities (with their fields) and the decisions (UX revision W3-E).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<EditKind>))]
public readonly partial record struct EditKind(string Value) : IStringEnum<EditKind>
{
    /// <summary><c>need</c></summary>
    public static EditKind Need { get; } = new("need");

    /// <summary><c>rule</c></summary>
    public static EditKind Rule { get; } = new("rule");

    /// <summary><c>example</c></summary>
    public static EditKind Example { get; } = new("example");

    /// <summary><c>access</c></summary>
    public static EditKind Access { get; } = new("access");

    /// <summary><c>entity</c></summary>
    public static EditKind Entity { get; } = new("entity");

    /// <summary><c>decision</c></summary>
    public static EditKind Decision { get; } = new("decision");

    /// <summary><c>screen</c></summary>
    public static EditKind Screen { get; } = new("screen");

    /// <summary><c>role</c></summary>
    public static EditKind Role { get; } = new("role");

    /// <summary><c>journey</c></summary>
    public static EditKind Journey { get; } = new("journey");

    /// <summary><c>term</c></summary>
    public static EditKind Term { get; } = new("term");

    /// <summary><c>resource</c></summary>
    public static EditKind Resource { get; } = new("resource");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "need"
                or "rule"
                or "example"
                or "access"
                or "entity"
                or "decision"
                or "screen"
                or "role"
                or "journey"
                or "term"
                or "resource";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>need</c></summary>
        public const string Need = "need";

        /// <summary><c>rule</c></summary>
        public const string Rule = "rule";

        /// <summary><c>example</c></summary>
        public const string Example = "example";

        /// <summary><c>access</c></summary>
        public const string Access = "access";

        /// <summary><c>entity</c></summary>
        public const string Entity = "entity";

        /// <summary><c>decision</c></summary>
        public const string Decision = "decision";

        /// <summary><c>screen</c></summary>
        public const string Screen = "screen";

        /// <summary><c>role</c></summary>
        public const string Role = "role";

        /// <summary><c>journey</c></summary>
        public const string Journey = "journey";

        /// <summary><c>term</c></summary>
        public const string Term = "term";

        /// <summary><c>resource</c></summary>
        public const string Resource = "resource";
    }

    static EditKind IStringEnum<EditKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator EditKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
