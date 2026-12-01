// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How an approval counts. A kind that escalates collects <c>Endorse</c> rows: the
/// organization vouches for the request and the platform decides.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ApprovalKind>))]
public readonly partial record struct ApprovalKind(string Value) : IStringEnum<ApprovalKind>
{
    /// <summary><c>approve</c></summary>
    public static ApprovalKind Approve { get; } = new("approve");

    /// <summary><c>endorse</c></summary>
    public static ApprovalKind Endorse { get; } = new("endorse");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "approve" or "endorse";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>approve</c></summary>
        public const string Approve = "approve";

        /// <summary><c>endorse</c></summary>
        public const string Endorse = "endorse";
    }

    static ApprovalKind IStringEnum<ApprovalKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ApprovalKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
