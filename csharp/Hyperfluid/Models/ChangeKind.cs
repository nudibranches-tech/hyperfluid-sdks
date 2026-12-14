// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What a Change does (ADR-0060 D13.1): it sorts the release notes and the board; the gates are the
/// same for every kind.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ChangeKind>))]
public readonly partial record struct ChangeKind(string Value) : IStringEnum<ChangeKind>
{
    /// <summary><c>feature</c></summary>
    public static ChangeKind Feature { get; } = new("feature");

    /// <summary><c>fix</c></summary>
    public static ChangeKind Fix { get; } = new("fix");

    /// <summary><c>chore</c></summary>
    public static ChangeKind Chore { get; } = new("chore");

    /// <summary><c>revert</c></summary>
    public static ChangeKind Revert { get; } = new("revert");

    /// <summary><c>convention</c></summary>
    public static ChangeKind Convention { get; } = new("convention");

    /// <summary><c>describe</c></summary>
    public static ChangeKind Describe { get; } = new("describe");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "feature" or "fix" or "chore" or "revert" or "convention" or "describe";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>feature</c></summary>
        public const string Feature = "feature";

        /// <summary><c>fix</c></summary>
        public const string Fix = "fix";

        /// <summary><c>chore</c></summary>
        public const string Chore = "chore";

        /// <summary><c>revert</c></summary>
        public const string Revert = "revert";

        /// <summary><c>convention</c></summary>
        public const string Convention = "convention";

        /// <summary><c>describe</c></summary>
        public const string Describe = "describe";
    }

    static ChangeKind IStringEnum<ChangeKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ChangeKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
