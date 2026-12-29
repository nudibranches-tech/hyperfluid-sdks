// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Permission level granted to the user on the target database.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<AirflowConnectionPermissionLevel>))]
public readonly partial record struct AirflowConnectionPermissionLevel(string Value)
    : IStringEnum<AirflowConnectionPermissionLevel>
{
    /// <summary><c>viewer</c></summary>
    public static AirflowConnectionPermissionLevel Viewer { get; } = new("viewer");

    /// <summary><c>editor</c></summary>
    public static AirflowConnectionPermissionLevel Editor { get; } = new("editor");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "viewer" or "editor";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>viewer</c></summary>
        public const string Viewer = "viewer";

        /// <summary><c>editor</c></summary>
        public const string Editor = "editor";
    }

    static AirflowConnectionPermissionLevel IStringEnum<AirflowConnectionPermissionLevel>.FromValue(string value) =>
        new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator AirflowConnectionPermissionLevel(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
