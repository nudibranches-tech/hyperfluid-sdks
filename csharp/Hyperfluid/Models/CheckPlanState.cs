// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Whether a release carries the check of an Example.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<CheckPlanState>))]
public readonly partial record struct CheckPlanState(string Value) : IStringEnum<CheckPlanState>
{
    /// <summary><c>written</c></summary>
    public static CheckPlanState Written { get; } = new("written");

    /// <summary><c>unwritten</c></summary>
    public static CheckPlanState Unwritten { get; } = new("unwritten");

    /// <summary><c>absent</c></summary>
    public static CheckPlanState Absent { get; } = new("absent");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "written" or "unwritten" or "absent";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>written</c></summary>
        public const string Written = "written";

        /// <summary><c>unwritten</c></summary>
        public const string Unwritten = "unwritten";

        /// <summary><c>absent</c></summary>
        public const string Absent = "absent";
    }

    static CheckPlanState IStringEnum<CheckPlanState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator CheckPlanState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
