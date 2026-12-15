// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Sortable columns of the access inventory. No <c>sort</c> keeps the default
/// order: by principal, then each principal's lines as they are read. That
/// default compares names case-sensitively, while <c>principal</c> compares them
/// case-insensitively, so the two can differ where only the case of a name's
/// first letters tells principals apart.
/// </summary>
/// <remarks>
/// The server does not know the screen's translated labels, so the columns
/// whose cell is a sentence sort on what the sentence is built from: <c>what</c> on
/// the role's name or the permission key, <c>through</c> and <c>origin</c> on their
/// kind. Empty values (an organization-wide line under <c>where</c>, access without
/// an end under <c>until</c>, an unrecorded date or origin) come last in both
/// directions.
/// </remarks>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<AccessInventorySort>))]
public readonly partial record struct AccessInventorySort(string Value) : IStringEnum<AccessInventorySort>
{
    /// <summary><c>principal</c></summary>
    public static AccessInventorySort Principal { get; } = new("principal");

    /// <summary><c>what</c></summary>
    public static AccessInventorySort What { get; } = new("what");

    /// <summary><c>where</c></summary>
    public static AccessInventorySort Where { get; } = new("where");

    /// <summary><c>through</c></summary>
    public static AccessInventorySort Through { get; } = new("through");

    /// <summary><c>origin</c></summary>
    public static AccessInventorySort Origin { get; } = new("origin");

    /// <summary><c>until</c></summary>
    public static AccessInventorySort Until { get; } = new("until");

    /// <summary><c>created</c></summary>
    public static AccessInventorySort Created { get; } = new("created");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "principal" or "what" or "where" or "through" or "origin" or "until" or "created";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>principal</c></summary>
        public const string Principal = "principal";

        /// <summary><c>what</c></summary>
        public const string What = "what";

        /// <summary><c>where</c></summary>
        public const string Where = "where";

        /// <summary><c>through</c></summary>
        public const string Through = "through";

        /// <summary><c>origin</c></summary>
        public const string Origin = "origin";

        /// <summary><c>until</c></summary>
        public const string Until = "until";

        /// <summary><c>created</c></summary>
        public const string Created = "created";
    }

    static AccessInventorySort IStringEnum<AccessInventorySort>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator AccessInventorySort(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
